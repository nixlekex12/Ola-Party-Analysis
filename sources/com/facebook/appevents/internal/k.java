package com.facebook.appevents.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class k {

    @NotNull
    public static final k a = null;
    private static final String b = null;

    @NotNull
    private static final String[] c = null;

    @Metadata
    public static final class a implements InvocationHandler {
        final /* synthetic */ Object a;
        final /* synthetic */ Ref$ObjectRef<String> b;
        final /* synthetic */ ReentrantLock c;
        final /* synthetic */ Condition d;

        a(Object r1, Ref$ObjectRef<String> r2, ReentrantLock r3, Condition r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        /* JADX WARN: Type inference failed for: r8v10, types: [T, java.lang.String] */
        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@Nullable Object r7, @NotNull Method r8, @NotNull Object[] r9) {
            Intrinsics.checkNotNullParameter(r8, "method");
            Intrinsics.checkNotNullParameter(r9, "objects");
            if (Intrinsics.c(r8.getName(), "onChecksumsReady") == false) goto L29;
            if (r9.length != 1) goto L29;
            Object r10 = r9[0];     // Catch: Throwable -> L30
            if ((r10 instanceof List) == false) goto L29;
            Iterator r11 = ((List) r10).iterator();     // Catch: Throwable -> L30
        L11:
            if (r11.hasNext() == false) goto L29;
            Object r1 = r11.next();     // Catch: Throwable -> L30
            if (r1 == null) goto L11;
            Method r2 = r1.getClass().getMethod("getSplitName", new Class[0]);     // Catch: Throwable -> L30
            Intrinsics.checkNotNullExpressionValue(r2, "c.javaClass.getMethod(\"getSplitName\")");     // Catch: Throwable -> L30
            Method r3 = r1.getClass().getMethod("getType", new Class[0]);     // Catch: Throwable -> L30
            Intrinsics.checkNotNullExpressionValue(r3, "c.javaClass.getMethod(\"getType\")");     // Catch: Throwable -> L30
            if (r2.invoke(r1, new Object[0]) != null) goto L11;
            if (Intrinsics.c(r3.invoke(r1, new Object[0]), this.a) == false) goto L11;
            Method r12 = r1.getClass().getMethod("getValue", new Class[0]);     // Catch: Throwable -> L30
            Intrinsics.checkNotNullExpressionValue(r12, "c.javaClass.getMethod(\"getValue\")");     // Catch: Throwable -> L30
            Object r13 = r12.invoke(r1, new Object[0]);     // Catch: Throwable -> L30
            if (r13 == null) goto L28;
            Ref$ObjectRef<String> r14 = this.b;     // Catch: Throwable -> L30
            r14.element = new BigInteger(1, (byte[]) r13).toString(16);     // Catch: Throwable -> L30
            this.c.lock();     // Catch: Throwable -> L30
            this.d.signalAll();     // Catch: Throwable -> L24
            this.c.unlock();     // Catch: Throwable -> L30
            return null;
        L24:
            th = move-exception;
            this.c.unlock();     // Catch: Throwable -> L30
            throw th;     // Catch: Throwable -> L30
        L28:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");     // Catch: Throwable -> L30
        L29:
            return null;
        }
    }

    static {
        a = new k();
        b = k.class.getSimpleName();
        c = new String[]{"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"};
    }

    private k() {
    }

    @JvmStatic
    @NotNull
    public static final String a(@Nullable String r2) throws Exception {
        return a.c(new File(r2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @Nullable
    public static final String b(@NotNull Context r18, @Nullable Long r19) {
        Intrinsics.checkNotNullParameter(r18, "context");
        CertificateFactory r0 = CertificateFactory.getInstance("X.509");
        String[] r2 = c;
        ArrayList r3 = new ArrayList(r2.length);
        int r4 = r2.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3.add(r0.generateCertificate(new ByteArrayInputStream(Base64.decode(r2[r6], 0))));
        r6 = r6 + 1;
        goto L3
    L5:
        List r1 = r.X0(r3);
        Ref$ObjectRef r5 = new Ref$ObjectRef();
        ReentrantLock r7 = new ReentrantLock();
        Condition r8 = r7.newCondition();
        r7.lock();
        Field r9 = Class.forName("android.content.pm.Checksum").getField("TYPE_WHOLE_MD5");     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r9, "checksumClass.getField(\"TYPE_WHOLE_MD5\")");     // Catch: Throwable -> L13
        Object r10 = r9.get(null);     // Catch: Throwable -> L13
        Class<?> r11 = Class.forName("android.content.pm.PackageManager$OnChecksumsReadyListener");     // Catch: Throwable -> L13
        Object r12 = Proxy.newProxyInstance(k.class.getClassLoader(), new Class[]{r11}, new a(r10, r5, r7, r8));     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r12, "var resultChecksum: String? = null\n    val lock = ReentrantLock()\n    val checksumReady = lock.newCondition()\n    lock.lock()\n\n    try {\n      val checksumClass = Class.forName(\"android.content.pm.Checksum\")\n      val typeWholeMd5Field: Field = checksumClass.getField(\"TYPE_WHOLE_MD5\")\n      val TYPE_WHOLE_MD5 = typeWholeMd5Field.get(null)\n      val checksumReadyListenerClass =\n          Class.forName(\"android.content.pm.PackageManager\\$OnChecksumsReadyListener\")\n      val listener: Any =\n          Proxy.newProxyInstance(\n              HashUtils::class.java.classLoader,\n              arrayOf(checksumReadyListenerClass),\n              object : InvocationHandler {\n                override operator fun invoke(o: Any?, method: Method, objects: Array<Any>): Any? {\n                  try {\n                    if (method.name == \"onChecksumsReady\" &&\n                        objects.size == 1 &&\n                        objects[0] is List<*>) {\n                      val list = objects[0] as List<*>\n                      for (c in list) {\n                        if (c != null) {\n                          val getSplitNameMethod: Method = c.javaClass.getMethod(\"getSplitName\")\n                          val getTypeMethod: Method = c.javaClass.getMethod(\"getType\")\n                          if (getSplitNameMethod.invoke(c) == null &&\n                              getTypeMethod.invoke(c) == TYPE_WHOLE_MD5) {\n                            val getValueMethod: Method = c.javaClass.getMethod(\"getValue\")\n                            val checksumValue = getValueMethod.invoke(c) as ByteArray\n                            resultChecksum = BigInteger(1, checksumValue).toString(16)\n                            lock.lock()\n                            try {\n                              checksumReady.signalAll()\n                            } finally {\n                              lock.unlock()\n                            }\n                            return null\n                          }\n                        }\n                      }\n                    }\n                  } catch (t: Throwable) {\n                    Log.d(TAG, \"Can't fetch checksum.\", t)\n                  }\n                  return null\n                }\n              })");     // Catch: Throwable -> L13
        Method r13 = PackageManager.class.getMethod("requestChecksums", new Class[]{String.class, Boolean.TYPE, Integer.TYPE, List.class, r11});     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r13, "PackageManager::class\n              .java\n              .getMethod(\n                  \"requestChecksums\",\n                  String::class.java,\n                  Boolean::class.javaPrimitiveType,\n                  Int::class.javaPrimitiveType,\n                  MutableList::class.java,\n                  checksumReadyListenerClass)");     // Catch: Throwable -> L13
        r13.invoke(r18.getPackageManager(), new Object[]{r18.getPackageName(), Boolean.FALSE, r10, r.X0(r1), r12});     // Catch: Throwable -> L13
        if (r19 != null) goto L9;
        r8.await();     // Catch: Throwable -> L13
    L10:
        String r14 = (String) r5.element;     // Catch: Throwable -> L13
        r7.unlock();
        return r14;
    L9:
        r8.awaitNanos(r19.longValue());     // Catch: Throwable -> L13
    L13:
        r7.unlock();
        return null;
    }

    private final String c(File r5) throws Exception {
        BufferedInputStream r0 = new BufferedInputStream(new FileInputStream(r5), Segment.SHARE_MINIMUM);
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L12
        byte[] r6 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L12
    L4:
        int r2 = r0.read(r6);     // Catch: Throwable -> L12
        if (r2 <= 0) goto L8;
        r1.update(r6, 0, r2);     // Catch: Throwable -> L12
    L8:
        if (r2 != (-1)) goto L4;
        String r7 = new BigInteger(1, r1.digest()).toString(16);     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r7, "BigInteger(1, md.digest()).toString(16)");     // Catch: Throwable -> L12
        kotlin.io.b.a(r0, null);
        return r7;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        kotlin.io.b.a(r0, th);
        throw th;
    }
}
