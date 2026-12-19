package androidx.multidex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final Set<File> a = null;
    private static final boolean b = false;

    /* JADX INFO: renamed from: androidx.multidex.a$a, reason: collision with other inner class name */
    private static final class C0074a {
        static void a(ClassLoader r5, List<? extends File> r6, File r7) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException {
            Object r8 = a.a(r5, "pathList").get(r5);
            ArrayList r0 = new ArrayList();
            a.b(r8, "dexElements", b(r8, new ArrayList(r6), r7, r0));
            if (r0.size() <= 0) goto L14;
            Iterator r9 = r0.iterator();
        L6:
            if (r9.hasNext() == false) goto L8;
            Log.w("MultiDex", "Exception in makeDexElement", (IOException) r9.next());
            goto L6
        L8:
            Field r10 = a.a(r8, "dexElementsSuppressedExceptions");
            IOException[] r11 = (IOException[]) r10.get(r8);
            if (r11 != null) goto L11;
            IOException[] r12 = (IOException[]) r0.toArray(new IOException[r0.size()]);
        L12:
            r10.set(r8, r12);
            IOException r13 = new IOException("I/O exception during makeDexElement");
            r13.initCause((Throwable) r0.get(0));
            throw r13;
        L11:
            IOException[] r2 = new IOException[r0.size() + r11.length];
            r0.toArray(r2);
            System.arraycopy(r11, 0, r2, r0.size(), r11.length);
            r12 = r2;
            goto L12
        }

        private static Object[] b(Object r6, ArrayList<File> r7, File r8, ArrayList<IOException> r9) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            return (Object[]) a.c(r6, "makeDexElements", new Class[]{ArrayList.class, File.class, ArrayList.class}).invoke(r6, new Object[]{r7, r8, r9});
        }
    }

    static {
        a = new HashSet();
        b = m(System.getProperty("java.vm.version"));
    }

    static /* synthetic */ Field a(Object r0, String r1) throws NoSuchFieldException {
        return g(r0, r1);
    }

    static /* synthetic */ void b(Object r0, String r1, Object[] r2) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        f(r0, r1, r2);
    }

    static /* synthetic */ Method c(Object r0, String r1, Class[] r2) throws NoSuchMethodException {
        return h(r0, r1, r2);
    }

    private static void d(Context r8) throws Exception {
        File r0 = new File(r8.getFilesDir(), "secondary-dexes");
        if (r0.isDirectory() == false) goto L23;
        Log.i("MultiDex", "Clearing old secondary dex dir (" + r0.getPath() + ").");
        File[] r9 = r0.listFiles();
        if (r9 != null) goto L8;
        Log.w("MultiDex", "Failed to list secondary dex dir content (" + r0.getPath() + ").");
        return;
    L8:
        int r1 = r9.length;
        int r3 = 0;
    L9:
        if (r3 >= r1) goto L16;
        File r4 = r9[r3];
        Log.i("MultiDex", "Trying to delete old file " + r4.getPath() + " of size " + r4.length());
        if (r4.delete() == true) goto L13;
        Log.w("MultiDex", "Failed to delete old file " + r4.getPath());
    L14:
        r3 = r3 + 1;
        goto L9
    L13:
        Log.i("MultiDex", "Deleted old file " + r4.getPath());
        goto L14
    L16:
        if (r0.delete() == true) goto L18;
        Log.w("MultiDex", "Failed to delete secondary dex dir " + r0.getPath());
        return;
    L18:
        Log.i("MultiDex", "Deleted old secondary dex dir " + r0.getPath());
        return;
    }

    private static void e(Context r5, File r6, File r7, String r8, String r9, boolean r10) throws IOException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, SecurityException, ClassNotFoundException, InstantiationException {
        Set<File> r0 = a;
        monitor-enter(r0);
    L41:
        th = move-exception;
        throw th;
    L5:
        if (r0.contains(r6) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L41
        return;
    L8:
        r0.add(r6);     // Catch: Throwable -> L41
        Log.w("MultiDex", "MultiDex is not guaranteed to work in SDK version " + Build.VERSION.SDK_INT + ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\"" + System.getProperty("java.vm.version") + "\"");     // Catch: Throwable -> L41
        ClassLoader r1 = r5.getClassLoader();     // Catch: RuntimeException -> L37 Throwable -> L41
        if (r1 != null) goto L45;
        Log.e("MultiDex", "Context class loader is null. Must be running in test mode. Skip patching.");     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        return;
    L45:
        d(r5);     // Catch: Throwable -> L16
    L18:
        File r11 = j(r5, r7, r8);     // Catch: Throwable -> L41
        MultiDexExtractor r12 = new MultiDexExtractor(r6, r11);     // Catch: Throwable -> L41
        IOException e = null;
    L34:
        th = move-exception;
        r12.close();     // Catch: IOException -> L44 Throwable -> L41
    L36:
        throw th;     // Catch: Throwable -> L41
    L53:
        l(r1, r11, r12.i(r5, r9, false));     // Catch: IOException -> L23 Throwable -> L34
    L48:
        r12.close();     // Catch: IOException -> L28 Throwable -> L41
    L29:
        if (e != null) goto L32;
        monitor-exit(r0);     // Catch: Throwable -> L41
        return;
    L32:
        throw e;     // Catch: Throwable -> L41
    L28:
        e = e;
        goto L29
    L23:
        e = move-exception;
        if (r10 == false) goto L33;
        Log.w("MultiDex", "Failed to install extracted secondary dex files, retrying with forced extraction", e);     // Catch: Throwable -> L34
        l(r1, r11, r12.i(r5, r9, true));     // Catch: Throwable -> L34
        goto L48
    L33:
        throw e;     // Catch: Throwable -> L34
    L16:
        th = move-exception;
        Log.w("MultiDex", "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning.", th);     // Catch: Throwable -> L41
        goto L18
    L37:
        e = move-exception;
        Log.w("MultiDex", "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", e);     // Catch: Throwable -> L41
    }

    private static void f(Object r4, String r5, Object[] r6) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        Field r7 = g(r4, r5);
        Object[] r0 = (Object[]) r7.get(r4);
        Object[] r1 = (Object[]) Array.newInstance(r0.getClass().getComponentType(), r0.length + r6.length);
        System.arraycopy(r0, 0, r1, 0, r0.length);
        System.arraycopy(r6, 0, r1, r0.length, r6.length);
        r7.set(r4, r1);
    }

    private static Field g(Object r3, String r4) throws NoSuchFieldException {
        Class<?> r0 = r3.getClass();
    L3:
        if (r0 == null) goto L10;
        Field r1 = r0.getDeclaredField(r4);     // Catch: NoSuchFieldException -> L8
        if (r1.isAccessible() == true) goto L7;
        r1.setAccessible(true);     // Catch: NoSuchFieldException -> L8
    L7:
        return r1;
    L8:
        r0 = r0.getSuperclass();
        goto L3
    L10:
        throw new NoSuchFieldException("Field " + r4 + " not found in " + r3.getClass());
    }

    private static Method h(Object r3, String r4, Class<?>... r5) throws NoSuchMethodException {
        Class<?> r0 = r3.getClass();
    L3:
        if (r0 == null) goto L10;
        Method r1 = r0.getDeclaredMethod(r4, r5);     // Catch: NoSuchMethodException -> L8
        if (r1.isAccessible() == true) goto L7;
        r1.setAccessible(true);     // Catch: NoSuchMethodException -> L8
    L7:
        return r1;
    L8:
        r0 = r0.getSuperclass();
        goto L3
    L10:
        throw new NoSuchMethodException("Method " + r4 + " with parameters " + Arrays.asList(r5) + " not found in " + r3.getClass());
    }

    private static ApplicationInfo i(Context r2) {
        return r2.getApplicationInfo();
    L4:
        e = move-exception;
        Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e);
        return null;
    }

    private static File j(Context r2, File r3, String r4) throws IOException {
        File r0 = new File(r3, "code_cache");
        n(r0);     // Catch: IOException -> L5
    L6:
        File r5 = new File(r0, r4);
        n(r5);
        return r5;
    L5:
        r0 = new File(r2.getFilesDir(), "code_cache");
        n(r0);
        goto L6
    }

    public static void k(Context r7) {
        Log.i("MultiDex", "Installing application");
        if (b == false) goto L16;
        String r8 = "VM has multidex support, MultiDex support library is disabled.";
    L5:
        Log.i("MultiDex", r8);
        return;
    L16:
        ApplicationInfo r1 = i(r7);     // Catch: Exception -> L13
        if (r1 != null) goto L11;
        Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");     // Catch: Exception -> L13
        return;
    L11:
        e(r7, new File(r1.sourceDir), new File(r1.dataDir), "secondary-dexes", "", true);     // Catch: Exception -> L13
        r8 = "install done";
    L13:
        e = move-exception;
        Log.e("MultiDex", "MultiDex installation failure", e);
        throw new RuntimeException("MultiDex installation failed (" + e.getMessage() + ").");
    }

    private static void l(ClassLoader r1, File r2, List<? extends File> r3) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException, SecurityException, ClassNotFoundException, InstantiationException {
        if (r3.isEmpty() == true) goto L6;
        C0074a.a(r1, r3, r2);
        return;
    }

    static boolean m(String r5) {
        boolean r0 = false;
        if (r5 == null) goto L13;
        Matcher r1 = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(r5);
        if (r1.matches() == false) goto L13;
        int r3 = Integer.parseInt(r1.group(1));     // Catch: NumberFormatException -> L12
        int r2 = Integer.parseInt(r1.group(2));     // Catch: NumberFormatException -> L12
        if (r3 > 2) goto L11;
        if (r3 != 2) goto L13;
        if (r2 < 1) goto L13;
    L11:
        r0 = true;
    L13:
        StringBuilder r4 = new StringBuilder();
        r4.append("VM with version ");
        r4.append(r5);
        if (r0 == false) goto L16;
        String r6 = " has multidex support";
    L17:
        r4.append(r6);
        Log.i("MultiDex", r4.toString());
        return r0;
    L16:
        r6 = " does not have multidex support";
        goto L17
    }

    private static void n(File r4) throws IOException {
        r4.mkdir();
        if (r4.isDirectory() == true) goto L10;
        File r0 = r4.getParentFile();
        if (r0 != null) goto L7;
        String r1 = "Failed to create dir " + r4.getPath() + ". Parent file is null.";
    L8:
        Log.e("MultiDex", r1);
        throw new IOException("Failed to create directory " + r4.getPath());
    L7:
        r1 = "Failed to create dir " + r4.getPath() + ". parent file is a dir " + r0.isDirectory() + ", a file " + r0.isFile() + ", exists " + r0.exists() + ", readable " + r0.canRead() + ", writable " + r0.canWrite();
        goto L8
    }
}
