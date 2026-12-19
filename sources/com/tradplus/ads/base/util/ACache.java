package com.tradplus.ads.base.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.yy.base.taskexecutor.hook.f;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class ACache {
    private static Map<String, ACache> mInstanceMap;
    private ACacheManager mCache;

    /* JADX INFO: renamed from: com.tradplus.ads.base.util.ACache$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public class ACacheManager {
        private final AtomicInteger cacheCount;
        protected File cacheDir;
        private final AtomicLong cacheSize;
        private final int countLimit;
        private final Map<File, Long> lastUsageDates;
        private final long sizeLimit;
        final /* synthetic */ ACache this$0;

        private ACacheManager(ACache r1, File r2, long r3, int r5) {
            this.this$0 = r1;
            this.lastUsageDates = Collections.synchronizedMap(new HashMap());
            this.cacheDir = r2;
            this.sizeLimit = r3;
            this.countLimit = r5;
            this.cacheSize = new AtomicLong();
            this.cacheCount = new AtomicInteger();
            calculateCacheSizeAndCacheCount();
        }

        /* synthetic */ ACacheManager(ACache r1, File r2, long r3, int r5, AnonymousClass1 r6) {
            this(r1, r2, r3, r5);
        }

        static /* synthetic */ File access$100(ACacheManager r0, String r1) {
            return r0.newFile(r1);
        }

        static /* synthetic */ boolean access$1400(ACacheManager r0, String r1) {
            return r0.hasCache(r1);
        }

        static /* synthetic */ boolean access$1500(ACacheManager r0, String r1) {
            return r0.remove(r1);
        }

        static /* synthetic */ void access$1600(ACacheManager r0) {
            r0.clear();
        }

        static /* synthetic */ long access$1700(ACacheManager r0, File r1) {
            return r0.calculateSize(r1);
        }

        static /* synthetic */ Map access$1800(ACacheManager r0) {
            return r0.lastUsageDates;
        }

        static /* synthetic */ AtomicLong access$1900(ACacheManager r0) {
            return r0.cacheSize;
        }

        static /* synthetic */ void access$200(ACacheManager r0, File r1) {
            r0.put(r1);
        }

        static /* synthetic */ AtomicInteger access$2000(ACacheManager r0) {
            return r0.cacheCount;
        }

        static /* synthetic */ File access$400(ACacheManager r0, String r1) {
            return r0.get(r1);
        }

        private void calculateCacheSizeAndCacheCount() {
            f.h(new f(new AnonymousClass1(this), "\u200bcom.tradplus.ads.base.util.ACache$ACacheManager", "com.tradplus.ads.base.util.ACache$ACacheManager#calculateCacheSizeAndCacheCount"), "\u200bcom.tradplus.ads.base.util.ACache$ACacheManager").start();
        }

        private long calculateSize(File r3) {
            return r3.length();
        }

        private void clear() {
            this.lastUsageDates.clear();
            this.cacheSize.set(0);
            File[] r0 = this.cacheDir.listFiles();
            if (r0 == null) goto L7;
            int r1 = r0.length;
            int r2 = 0;
        L5:
            if (r2 >= r1) goto L9;
            r0[r2].delete();
            r2 = r2 + 1;
            goto L5
        L9:
            return;
        }

        private File get(String r4) {
            File r5 = newFile(r4);
            Long r0 = Long.valueOf(System.currentTimeMillis());
            r5.setLastModified(r0.longValue());
            this.lastUsageDates.put(r5, r0);
            return r5;
        }

        private boolean hasCache(String r1) {
            return newFile(r1).exists();
        }

        private File newFile(String r4) {
            return new File(this.cacheDir, r4.hashCode() + "");
        }

        private void put(File r8) {
            int r0 = this.cacheCount.get();
        L4:
            if ((r0 + 1) <= this.countLimit) goto L6;
            long r1 = removeNext();
            this.cacheSize.addAndGet(-r1);
            r0 = this.cacheCount.addAndGet(-1);
            goto L4
        L6:
            this.cacheCount.addAndGet(1);
            long r2 = calculateSize(r8);
            long r3 = this.cacheSize.get();
        L8:
            if ((r3 + r2) <= this.sizeLimit) goto L10;
            long r4 = removeNext();
            r3 = this.cacheSize.addAndGet(-r4);
            goto L8
        L10:
            this.cacheSize.addAndGet(r2);
            Long r5 = Long.valueOf(System.currentTimeMillis());
            r8.setLastModified(r5.longValue());
            this.lastUsageDates.put(r8, r5);
        }

        private boolean remove(String r1) {
            return get(r1).delete();
        }

        private long removeNext() {
            if (this.lastUsageDates.isEmpty() == false) goto L6;
            return 0;
        L6:
            Set<Map.Entry<File, Long>> r0 = this.lastUsageDates.entrySet();
            Map<File, Long> r1 = this.lastUsageDates;
            monitor-enter(r1);
            Iterator<Map.Entry<File, Long>> r2 = r0.iterator();     // Catch: Throwable -> L22
            File r3 = null;
            Long r4 = null;
        L10:
            if (r2.hasNext() == false) goto L17;
            Map.Entry<File, Long> r5 = r2.next();     // Catch: Throwable -> L22
            if (r3 == null) goto L13;
            Long r6 = r5.getValue();     // Catch: Throwable -> L22
            if (r6.longValue() >= r4.longValue()) goto L10;
            r3 = r5.getKey();     // Catch: Throwable -> L22
            r4 = r6;
            goto L10
        L13:
            r3 = r5.getKey();     // Catch: Throwable -> L22
            r4 = r5.getValue();     // Catch: Throwable -> L22
            goto L10
        L17:
            monitor-exit(r1);     // Catch: Throwable -> L22
            long r7 = calculateSize(r3);
            if (r3.delete() == false) goto L21;
            this.lastUsageDates.remove(r3);
        L21:
            return r7;
        L22:
            th = move-exception;
            throw th;
        }
    }

    private static class Utils {
        private Utils() {
        }

        private static byte[] Bitmap2Bytes(Bitmap r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            ByteArrayOutputStream r0 = new ByteArrayOutputStream();
            r3.compress(Bitmap.CompressFormat.PNG, 100, r0);
            return r0.toByteArray();
        }

        private static Bitmap Bytes2Bimap(byte[] r2) {
            if (r2.length != 0) goto L7;
            return null;
        L7:
            return BitmapFactory.decodeByteArray(r2, 0, r2.length);
        }

        static /* synthetic */ byte[] access$1000(Bitmap r0) {
            return Bitmap2Bytes(r0);
        }

        static /* synthetic */ Bitmap access$1100(byte[] r0) {
            return Bytes2Bimap(r0);
        }

        static /* synthetic */ Bitmap access$1200(Drawable r0) {
            return drawable2Bitmap(r0);
        }

        static /* synthetic */ Drawable access$1300(Bitmap r0) {
            return bitmap2Drawable(r0);
        }

        static /* synthetic */ String access$300(int r0, String r1) {
            return newStringWithDateInfo(r0, r1);
        }

        static /* synthetic */ boolean access$500(String r0) {
            return isDue(r0);
        }

        static /* synthetic */ String access$600(String r0) {
            return clearDateInfo(r0);
        }

        static /* synthetic */ byte[] access$700(int r0, byte[] r1) {
            return newByteArrayWithDateInfo(r0, r1);
        }

        static /* synthetic */ boolean access$800(byte[] r0) {
            return isDue(r0);
        }

        static /* synthetic */ byte[] access$900(byte[] r0) {
            return clearDateInfo(r0);
        }

        private static Drawable bitmap2Drawable(Bitmap r1) {
            if (r1 != null) goto L6;
            return null;
        L6:
            return new BitmapDrawable(r1);
        }

        private static String clearDateInfo(String r2) {
            if (r2 != null) goto L4;
            return r2;
        L4:
            if (hasDateInfo(r2.getBytes()) == true) goto L6;
            return r2;
        L6:
            return r2.substring(r2.indexOf(32) + 1, r2.length());
        }

        private static byte[] clearDateInfo(byte[] r2) {
            if (hasDateInfo(r2) == true) goto L5;
            return r2;
        L5:
            return copyOfRange(r2, indexOf(r2, ' ') + 1, r2.length);
        }

        private static byte[] copyOfRange(byte[] r2, int r3, int r4) {
            int r0 = r4 - r3;
            if (r0 < 0) goto L7;
            byte[] r5 = new byte[r0];
            System.arraycopy(r2, r3, r5, 0, Math.min(r2.length - r3, r0));
            return r5;
        L7:
            throw new IllegalArgumentException(r3 + " > " + r4);
        }

        private static String createDateInfo(int r3) {
            String r0 = System.currentTimeMillis() + "";
        L4:
            if (r0.length() >= 13) goto L7;
            r0 = "0" + r0;
            goto L4
        L7:
            return r0 + "-" + r3 + ' ';
        }

        private static Bitmap drawable2Bitmap(Drawable r5) {
            if (r5 != null) goto L5;
            return null;
        L5:
            int r0 = r5.getIntrinsicWidth();
            int r1 = r5.getIntrinsicHeight();
            if (r5.getOpacity() == (-1)) goto L8;
            Bitmap.Config r2 = Bitmap.Config.ARGB_8888;
        L9:
            Bitmap r3 = Bitmap.createBitmap(r0, r1, r2);
            Canvas r4 = new Canvas(r3);
            r5.setBounds(0, 0, r0, r1);
            r5.draw(r4);
            return r3;
        L8:
            r2 = Bitmap.Config.RGB_565;
            goto L9
        }

        private static String[] getDateInfoFromDate(byte[] r5) {
            if (hasDateInfo(r5) == true) goto L5;
            return null;
        L5:
            return new String[]{new String(copyOfRange(r5, 0, 13)), new String(copyOfRange(r5, 14, indexOf(r5, ' ')))};
        }

        private static boolean hasDateInfo(byte[] r2) {
            if (r2 != null) goto L4;
        L10:
            return false;
        L4:
            if (r2.length <= 15) goto L10;
            if (r2[13] != 45) goto L10;
            if (indexOf(r2, ' ') <= 14) goto L10;
            return true;
        }

        private static int indexOf(byte[] r2, char r3) {
            int r0 = 0;
        L4:
            if (r0 >= r2.length) goto L9;
            if (r2[r0] == r3) goto L7;
            r0 = r0 + 1;
            goto L4
        L7:
            return r0;
        L9:
            return -1;
        }

        private static boolean isDue(String r0) {
            return isDue(r0.getBytes());
        }

        private static boolean isDue(byte[] r10) {
            String[] r11 = getDateInfoFromDate(r10);
            if (r11 != null) goto L5;
        L13:
            return false;
        L5:
            if (r11.length != 2) goto L13;
            String r1 = r11[0];
        L8:
            if (r1.startsWith("0") == false) goto L10;
            r1 = r1.substring(1, r1.length());
            goto L8
        L10:
            long r2 = Long.valueOf(r1).longValue();
            long r4 = Long.valueOf(r11[1]).longValue();
            if (System.currentTimeMillis() <= (r2 + (r4 * 1000))) goto L13;
            return true;
        }

        private static byte[] newByteArrayWithDateInfo(int r3, byte[] r4) {
            byte[] r5 = createDateInfo(r3).getBytes();
            byte[] r0 = new byte[r5.length + r4.length];
            System.arraycopy(r5, 0, r0, 0, r5.length);
            System.arraycopy(r4, 0, r0, r5.length, r4.length);
            return r0;
        }

        private static String newStringWithDateInfo(int r1, String r2) {
            return createDateInfo(r1) + r2;
        }
    }

    static {
        mInstanceMap = new HashMap();
    }

    private ACache(File r9, long r10, int r12) {
        if (r9.exists() == false) goto L5;
    L8:
        this.mCache = new ACacheManager(this, r9, r10, r12, null);
        return;
    L5:
        if (r9.mkdirs() == true) goto L8;
        LogUtil.ownShow("create acache file failed.");
    }

    public static ACache get(Context r5, int r6) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r6 != TradPlusDataConstants.CACHETRADPLUSTYPE) goto L11;
        File r7 = new File(r5.getCacheDir(), "TradPlusCache");
    L9:
        return get(r7, 50000000, Integer.MAX_VALUE);
    L11:
        if (r6 != TradPlusDataConstants.CACHETYPE) goto L14;
        r7 = new File(r5.getCacheDir(), "CrossProCache");
        goto L9
    L14:
        if (r6 != TradPlusDataConstants.CACHEADXTYPE) goto L17;
        r7 = new File(r5.getCacheDir(), "AdxCache");
        goto L9
    L17:
        if (r6 != TradPlusDataConstants.TRACKTYPE) goto L20;
        r7 = new File(r5.getCacheDir(), "TrackCache");
        goto L9
    L20:
        if (r6 != TradPlusDataConstants.CACHETRADPLUSCONFIGTYPE) goto L22;
        r7 = new File(r5.getCacheDir(), "ConfigCache");
        goto L9
    L22:
        return null;
    }

    public static ACache get(Context r2, long r3, int r5) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return get(new File(r2.getCacheDir(), "TradPlusCache"), r3, r5);
    }

    public static ACache get(File r3) {
        return get(r3, 50000000, Integer.MAX_VALUE);
    }

    public static ACache get(File r3, long r4, int r6) {
        ACache r0 = mInstanceMap.get(r3.getAbsoluteFile() + myPid());
        if (r0 != null) goto L6;
        ACache r1 = new ACache(r3, r4, r6);
        mInstanceMap.put(r3.getAbsolutePath() + myPid(), r1);
        return r1;
    L6:
        return r0;
    }

    private static File getEnvironmentCacheDir(Context r1, String r2) {
        File r3 = r1.getExternalFilesDir(r2);
        LogUtil.ownShow("%%%11111111111111111111111" + r3.createNewFile());     // Catch: IOException -> L5
    L8:
        if (r3.exists() == false) goto L10;
        return r3;
    L10:
        if (r3.mkdirs() == true) goto L16;
        return null;
    L16:
        return r3;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    private static File getEnvironmentStorageDir(Context r0, String r1) {
        File r2 = Environment.getExternalStoragePublicDirectory(r1);
        if (r2.exists() == false) goto L5;
        return r2;
    L5:
        if (r2.mkdirs() == true) goto L9;
        return null;
    L9:
        return r2;
    }

    private static String myPid() {
        return "_" + Process.myPid();
    }

    public void clear() {
        ACacheManager r0 = this.mCache;
        if (r0 != null) goto L5;
        return;
    L5:
        ACacheManager.access$1600(r0);
    }

    public File file(String r3) {
        ACacheManager r0 = this.mCache;
        if (r0 != null) goto L5;
        return null;
    L5:
        File r4 = ACacheManager.access$100(r0, r3);
        if (r4.exists() == false) goto L8;
        return r4;
    L8:
        return null;
    }

    public byte[] getAsBinary(String r6) {
        ACacheManager r0 = this.mCache;
        RandomAccessFile r1 = null;
        if (r0 != null) goto L59;
        return null;
    L59:
        File r2 = ACacheManager.access$400(r0, r6);     // Catch: Throwable -> L27 Exception -> L29
        if (r2.exists() == true) goto L8;
        return null;
    L8:
        RandomAccessFile r3 = new RandomAccessFile(r2, "r");     // Catch: Throwable -> L27 Exception -> L29
        byte[] r4 = new byte[(int) r3.length()];     // Catch: Throwable -> L23 Exception -> L25
        r3.read(r4);     // Catch: Throwable -> L23 Exception -> L25
        if (Utils.access$800(r4) == true) goto L47;
        byte[] r7 = Utils.access$900(r4);     // Catch: Throwable -> L23 Exception -> L25
        r3.close();     // Catch: IOException -> L14
    L16:
        return r7;
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L16
    L47:
        r3.close();     // Catch: IOException -> L19
    L21:
        remove(r6);
        return null;
    L19:
        e = move-exception;
        e.printStackTrace();
    L25:
        e = e;
    L49:
        e.printStackTrace();     // Catch: Throwable -> L38
        if (r3 != null) goto L51;
    L37:
        return null;
    L51:
        r3.close();     // Catch: IOException -> L35
    L35:
        e = move-exception;
        e.printStackTrace();
    L38:
        th = th;
        r1 = r3;
    L40:
        r3 = r1;
    L41:
        if (r3 != null) goto L53;
    L46:
        throw th;
    L53:
        r3.close();     // Catch: IOException -> L44
    L44:
        e = move-exception;
        e.printStackTrace();
    L23:
        th = th;
        goto L41
    L29:
        e = e;
        r3 = null;
    L27:
        th = th;
        goto L40
    }

    public Bitmap getAsBitmap(String r2) {
        if (getAsBinary(r2) != null) goto L7;
        return null;
    L7:
        return Utils.access$1100(getAsBinary(r2));
    }

    public Drawable getAsDrawable(String r2) {
        if (getAsBinary(r2) != null) goto L7;
        return null;
    L7:
        return Utils.access$1300(Utils.access$1100(getAsBinary(r2)));
    }

    public JSONArray getAsJSONArray(String r3) {
        String r4 = getAsString(r3);
        if (TextUtils.isEmpty(r4) == false) goto L10;
        return null;
    L10:
        return new JSONArray(r4);
    L7:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public JSONObject getAsJSONObject(String r2) {
        return new JSONObject(getAsString(r2));
    L5:
        return null;
    }

    public Object getAsObject(String r5) {
        byte[] r6 = getAsBinary(r5);
        ObjectInputStream r0 = null;
        if (r6 != null) goto L69;
        return null;
    L69:
        ByteArrayInputStream r1 = new ByteArrayInputStream(r6);     // Catch: Throwable -> L22 Exception -> L24
        ObjectInputStream r7 = new ObjectInputStream(r1);     // Catch: Throwable -> L18 Exception -> L20
        Object r2 = r7.readObject();     // Catch: Exception -> L16 Throwable -> L38
        r1.close();     // Catch: IOException -> L9
    L58:
        r7.close();     // Catch: IOException -> L13
    L15:
        return r2;
    L13:
        e = move-exception;
        e.printStackTrace();
    L9:
        e = move-exception;
        e.printStackTrace();
    L16:
        e = e;
    L26:
        e.printStackTrace();     // Catch: Throwable -> L38
        if (r1 != null) goto L62;
    L32:
        if (r7 != null) goto L52;
    L37:
        return null;
    L52:
        r7.close();     // Catch: IOException -> L35
    L35:
        e = move-exception;
        e.printStackTrace();
        goto L37
    L62:
        r1.close();     // Catch: IOException -> L30
    L30:
        e = move-exception;
        e.printStackTrace();
    L38:
        Throwable th = th;
    L39:
        Throwable r3 = th;
        r0 = r7;
        Throwable th2 = r3;
    L40:
        if (r1 != null) goto L56;
    L45:
        if (r0 == null) goto L71;
        r0.close();     // Catch: IOException -> L48
        throw th2;
    L48:
        e = move-exception;
        e.printStackTrace();
        throw th2;
    L71:
        throw th2;
    L56:
        r1.close();     // Catch: IOException -> L43
    L43:
        e = move-exception;
        e.printStackTrace();
        goto L45
    L20:
        e = move-exception;
        e = e;
        r7 = null;
    L18:
        th2 = th;
        goto L40
    L24:
        e = e;
        r7 = null;
        r1 = null;
    L22:
        th = move-exception;
        r1 = null;
        th = th;
        r7 = null;
        goto L39
    }

    public String getAsString(String r6) {
        ACacheManager r0 = this.mCache;
        String r1 = "";
        if (r0 != null) goto L5;
        return "";
    L5:
        File r2 = ACacheManager.access$400(r0, r6);
        BufferedReader r3 = null;
        if (r2.exists() == true) goto L62;
        return null;
    L62:
        BufferedReader r4 = new BufferedReader(new FileReader(r2));     // Catch: Throwable -> L30 IOException -> L32
    L60:
        String r5 = r4.readLine();     // Catch: Throwable -> L26 IOException -> L28
        if (r5 == null) goto L13;
        r1 = r1 + r5;     // Catch: Throwable -> L26 IOException -> L28
        goto L60
    L13:
        if (Utils.access$500(r1) == true) goto L50;
        String r7 = Utils.access$600(r1);     // Catch: Throwable -> L26 IOException -> L28
        r4.close();     // Catch: IOException -> L17
    L19:
        return r7;
    L17:
        e = move-exception;
        e.printStackTrace();
        goto L19
    L50:
        r4.close();     // Catch: IOException -> L22
    L24:
        remove(r6);
        return null;
    L22:
        e = move-exception;
        e.printStackTrace();
    L28:
        e = e;
    L54:
        e.printStackTrace();     // Catch: Throwable -> L41
        if (r4 != null) goto L52;
    L40:
        return null;
    L52:
        r4.close();     // Catch: IOException -> L38
    L38:
        e = move-exception;
        e.printStackTrace();
    L41:
        th = th;
        r3 = r4;
    L43:
        r4 = r3;
    L44:
        if (r4 != null) goto L56;
    L49:
        throw th;
    L56:
        r4.close();     // Catch: IOException -> L47
    L47:
        e = move-exception;
        e.printStackTrace();
    L26:
        th = th;
        goto L44
    L32:
        e = e;
        r4 = null;
    L30:
        th = th;
        goto L43
    }

    public boolean hasCache(String r2) {
        ACacheManager r0 = this.mCache;
        if (r0 != null) goto L7;
        return false;
    L7:
        return ACacheManager.access$1400(r0, r2);
    }

    public void put(String r1, Bitmap r2) {
        put(r1, Utils.access$1000(r2));
    }

    public void put(String r1, Bitmap r2, int r3) {
        put(r1, Utils.access$1000(r2), r3);
    }

    public void put(String r1, Drawable r2) {
        put(r1, Utils.access$1200(r2));
    }

    public void put(String r1, Drawable r2, int r3) {
        put(r1, Utils.access$1200(r2), r3);
    }

    public void put(String r2, Serializable r3) {
        put(r2, r3, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ObjectOutputStream] */
    public void put(String r4, Serializable r5, int r6) {
        ?? r0 = 0;
        ?? r1 = 0;
        ByteArrayOutputStream r2 = new ByteArrayOutputStream();     // Catch: Throwable -> L14 Exception -> L16
        ?? r3 = new ObjectOutputStream(r2);     // Catch: Throwable -> L14 Exception -> L16
        r3.writeObject(r5);     // Catch: Throwable -> L10 Exception -> L12
        byte[] r7 = r2.toByteArray();     // Catch: Throwable -> L10 Exception -> L12
        r0 = -1;
        if (r6 == (-1)) goto L7;
        put(r4, r7, r6);     // Catch: Throwable -> L10 Exception -> L12
    L8:
        r3.close();     // Catch: IOException -> L23
    L25:
        return;
    L7:
        put(r4, r7);     // Catch: Throwable -> L10 Exception -> L12
    L12:
        e = e;
        r1 = r3;
    L17:
        e.printStackTrace();     // Catch: Throwable -> L14
        r1.close();     // Catch: IOException -> L23
        r0 = r1;
    L10:
        th = th;
    L28:
        r3.close();     // Catch: IOException -> L24
    L22:
        throw th;
    L14:
        th = th;
        r3 = r0;
    L16:
        e = e;
    }

    public void put(String r5, String r6) {
        ACacheManager r0 = this.mCache;
        if (r0 != null) goto L5;
        return;
    L5:
        File r7 = ACacheManager.access$100(r0, r5);
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        BufferedWriter r1 = null;
        BufferedWriter r2 = new BufferedWriter(new FileWriter(r7), Segment.SHARE_MINIMUM);     // Catch: Throwable -> L17 IOException -> L19
        r2.write(r6);     // Catch: Throwable -> L13 IOException -> L15
        r2.flush();     // Catch: IOException -> L24
        r2.close();     // Catch: IOException -> L24
    L36:
    L26:
        ACacheManager.access$200(this.mCache, r7);
        return;
    L15:
        e = e;
        r1 = r2;
    L20:
        e.printStackTrace();     // Catch: Throwable -> L17
        if (r1 == null) goto L26;
        r1.flush();     // Catch: IOException -> L24
        r1.close();     // Catch: IOException -> L24
    L13:
        th = th;
    L29:
        if (r2 != null) goto L42;
    L34:
        ACacheManager.access$200(this.mCache, r7);
        throw th;
    L42:
        r2.flush();     // Catch: IOException -> L32
        r2.close();     // Catch: IOException -> L32
    L32:
        e = move-exception;
        e.printStackTrace();
    L24:
        e = move-exception;
        e.printStackTrace();
    L19:
        e = e;
    L17:
        th = th;
        r2 = r1;
        goto L29
    }

    public void put(String r1, String r2, int r3) {
        put(r1, Utils.access$300(r3, r2));
    }

    public void put(String r1, JSONArray r2) {
        put(r1, r2.toString());
    }

    public void put(String r1, JSONArray r2, int r3) {
        put(r1, r2.toString(), r3);
    }

    public void put(String r1, JSONObject r2) {
        put(r1, r2.toString());
    }

    public void put(String r1, JSONObject r2, int r3) {
        put(r1, r2.toString(), r3);
    }

    public void put(String r3, byte[] r4) {
        ACacheManager r0 = this.mCache;
        if (r0 != null) goto L5;
        return;
    L5:
        File r5 = ACacheManager.access$100(r0, r3);
        FileOutputStream r1 = null;
        FileOutputStream r2 = new FileOutputStream(r5);     // Catch: Throwable -> L14 Exception -> L16
        r2.write(r4);     // Catch: Throwable -> L10 Exception -> L12
        r2.flush();     // Catch: IOException -> L21
        r2.close();     // Catch: IOException -> L21
    L37:
    L23:
        ACacheManager.access$200(this.mCache, r5);
        return;
    L12:
        e = e;
        r1 = r2;
    L17:
        e.printStackTrace();     // Catch: Throwable -> L14
        if (r1 == null) goto L23;
        r1.flush();     // Catch: IOException -> L21
        r1.close();     // Catch: IOException -> L21
    L10:
        th = th;
    L26:
        if (r2 != null) goto L35;
    L31:
        ACacheManager.access$200(this.mCache, r5);
        throw th;
    L35:
        r2.flush();     // Catch: IOException -> L29
        r2.close();     // Catch: IOException -> L29
    L29:
        e = move-exception;
        e.printStackTrace();
    L16:
        e = e;
    L14:
        th = th;
        r2 = r1;
    L21:
        e = move-exception;
        e.printStackTrace();
        goto L23
    }

    public void put(String r1, byte[] r2, int r3) {
        put(r1, Utils.access$700(r3, r2));
    }

    public boolean remove(String r2) {
        ACacheManager r0 = this.mCache;
        if (r0 != null) goto L7;
        return false;
    L7:
        return ACacheManager.access$1500(r0, r2);
    }
}
