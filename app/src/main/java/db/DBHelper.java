package db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import model.Product;
import model.StockTransaction;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "khothngminh.db";
    private static final int DB_VERSION = 1;

    // tables
    private static final String TBL_PRODUCT = "products";
    private static final String TBL_TRANSACTION = "transactions";

    // products columns
    private static final String P_ID = "id";
    private static final String P_NAME = "name";
    private static final String P_SKU = "sku";
    private static final String P_QTY = "quantity";
    private static final String P_MIN = "min_quantity";
    private static final String P_PRICE = "price";
    private static final String P_LOC = "location";

    // transactions columns
    private static final String T_ID = "id";
    private static final String T_PRODUCT_ID = "product_id";
    private static final String T_PRODUCT_NAME = "product_name";
    private static final String T_TYPE = "type";
    private static final String T_QTY = "quantity";
    private static final String T_TIME = "timestamp";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createProducts = "CREATE TABLE " + TBL_PRODUCT + " (" +
                P_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                P_NAME + " TEXT, " +
                P_SKU + " TEXT, " +
                P_QTY + " INTEGER, " +
                P_MIN + " INTEGER, " +
                P_PRICE + " REAL, " +
                P_LOC + " TEXT" +
                ")";
        String createTransactions = "CREATE TABLE " + TBL_TRANSACTION + " (" +
                T_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                T_PRODUCT_ID + " INTEGER, " +
                T_PRODUCT_NAME + " TEXT, " +
                T_TYPE + " TEXT, " +
                T_QTY + " INTEGER, " +
                T_TIME + " INTEGER" +
                ")";
        db.execSQL(createProducts);
        db.execSQL(createTransactions);

        // optional: insert demo data
        ContentValues v = new ContentValues();
        v.put(P_NAME, "Demo Product A");
        v.put(P_SKU, "SKU-A");
        v.put(P_QTY, 10);
        v.put(P_MIN, 2);
        v.put(P_PRICE, 12.5);
        v.put(P_LOC, "Shelf A");
        db.insert(TBL_PRODUCT, null, v);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TBL_TRANSACTION);
        db.execSQL("DROP TABLE IF EXISTS " + TBL_PRODUCT);
        onCreate(db);
    }

    // CRUD Product
    public long insertProduct(Product p) {
        ContentValues v = new ContentValues();
        v.put(P_NAME, p.getName());
        v.put(P_SKU, p.getSku());
        v.put(P_QTY, p.getQuantity());
        v.put(P_MIN, p.getMinQuantity());
        v.put(P_PRICE, p.getPrice());
        v.put(P_LOC, p.getLocation());
        SQLiteDatabase db = getWritableDatabase();
        return db.insert(TBL_PRODUCT, null, v);
    }

    public int updateProduct(Product p) {
        ContentValues v = new ContentValues();
        v.put(P_NAME, p.getName());
        v.put(P_SKU, p.getSku());
        v.put(P_QTY, p.getQuantity());
        v.put(P_MIN, p.getMinQuantity());
        v.put(P_PRICE, p.getPrice());
        v.put(P_LOC, p.getLocation());
        SQLiteDatabase db = getWritableDatabase();
        return db.update(TBL_PRODUCT, v, P_ID + "=?", new String[]{String.valueOf(p.getId())});
    }

    public int deleteProduct(int productId) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TBL_PRODUCT, P_ID + "=?", new String[]{String.valueOf(productId)});
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TBL_PRODUCT + " ORDER BY " + P_NAME + " ASC", null);
        if (c.moveToFirst()) {
            do {
                Product p = new Product();
                p.setId(c.getInt(c.getColumnIndexOrThrow(P_ID)));
                p.setName(c.getString(c.getColumnIndexOrThrow(P_NAME)));
                p.setSku(c.getString(c.getColumnIndexOrThrow(P_SKU)));
                p.setQuantity(c.getInt(c.getColumnIndexOrThrow(P_QTY)));
                p.setMinQuantity(c.getInt(c.getColumnIndexOrThrow(P_MIN)));
                p.setPrice(c.getDouble(c.getColumnIndexOrThrow(P_PRICE)));
                p.setLocation(c.getString(c.getColumnIndexOrThrow(P_LOC)));
                list.add(p);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public Product getProductById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TBL_PRODUCT + " WHERE " + P_ID + "=?", new String[]{String.valueOf(id)});
        Product p = null;
        if (c.moveToFirst()) {
            p = new Product();
            p.setId(c.getInt(c.getColumnIndexOrThrow(P_ID)));
            p.setName(c.getString(c.getColumnIndexOrThrow(P_NAME)));
            p.setSku(c.getString(c.getColumnIndexOrThrow(P_SKU)));
            p.setQuantity(c.getInt(c.getColumnIndexOrThrow(P_QTY)));
            p.setMinQuantity(c.getInt(c.getColumnIndexOrThrow(P_MIN)));
            p.setPrice(c.getDouble(c.getColumnIndexOrThrow(P_PRICE)));
            p.setLocation(c.getString(c.getColumnIndexOrThrow(P_LOC)));
        }
        c.close();
        return p;
    }

    // Transactions + stock update (atomic)
    public long insertTransaction(StockTransaction t) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(T_PRODUCT_ID, t.getProductId());
        v.put(T_PRODUCT_NAME, t.getProductName());
        v.put(T_TYPE, t.getType());
        v.put(T_QTY, t.getQuantity());
        v.put(T_TIME, t.getTimestamp());
        return db.insert(TBL_TRANSACTION, null, v);
    }

    public boolean stockChange(int productId, String productName, String type, int deltaQty) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            // read current qty
            Cursor c = db.rawQuery("SELECT " + P_QTY + " FROM " + TBL_PRODUCT + " WHERE " + P_ID + "=?", new String[]{String.valueOf(productId)});
            if (!c.moveToFirst()) { c.close(); return false; }
            int current = c.getInt(0);
            c.close();
            int newQty = (type.equals("IN")) ? current + deltaQty : current - deltaQty;
            if (newQty < 0) newQty = 0; // prevent negative
            ContentValues v = new ContentValues();
            v.put(P_QTY, newQty);
            int updated = db.update(TBL_PRODUCT, v, P_ID + "=?", new String[]{String.valueOf(productId)});
            if (updated <= 0) { db.endTransaction(); return false; }

            ContentValues tv = new ContentValues();
            tv.put(T_PRODUCT_ID, productId);
            tv.put(T_PRODUCT_NAME, productName);
            tv.put(T_TYPE, type);
            tv.put(T_QTY, deltaQty);
            tv.put(T_TIME, System.currentTimeMillis());
            db.insert(TBL_TRANSACTION, null, tv);

            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
        }
    }

    public List<StockTransaction> getAllTransactions() {
        List<StockTransaction> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TBL_TRANSACTION + " ORDER BY " + T_TIME + " DESC", null);
        if (c.moveToFirst()) {
            do {
                StockTransaction t = new StockTransaction();
                t.setId(c.getInt(c.getColumnIndexOrThrow(T_ID)));
                t.setProductId(c.getInt(c.getColumnIndexOrThrow(T_PRODUCT_ID)));
                t.setProductName(c.getString(c.getColumnIndexOrThrow(T_PRODUCT_NAME)));
                t.setType(c.getString(c.getColumnIndexOrThrow(T_TYPE)));
                t.setQuantity(c.getInt(c.getColumnIndexOrThrow(T_QTY)));
                t.setTimestamp(c.getLong(c.getColumnIndexOrThrow(T_TIME)));
                list.add(t);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }
}

