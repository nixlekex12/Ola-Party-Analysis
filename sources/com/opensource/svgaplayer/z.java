package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import com.opensource.svgaplayer.proto.AudioEntity;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.opensource.svgaplayer.proto.MovieParams;
import com.opensource.svgaplayer.proto.SpriteEntity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class z {

    @NotNull
    private final String a;
    private boolean b;

    @Nullable
    private MovieEntity c;

    @NotNull
    private com.opensource.svgaplayer.utils.e d;
    private int e;
    private int f;

    @NotNull
    private List<com.opensource.svgaplayer.entities.e> g;

    @NotNull
    private List<com.opensource.svgaplayer.entities.a> h;

    @Nullable
    private SoundPool i;

    @Nullable
    private x.a j;

    @NotNull
    private HashMap<String, Bitmap> k;

    @NotNull
    private HashMap<String, com.opensource.svgaplayer.bitmap.a> l;

    @NotNull
    private HashMap<String, Integer> m;

    @NotNull
    private File n;
    private int o;
    private int p;

    @NotNull
    private String q;

    @Nullable
    private com.opensource.svgaplayer.trace.d r;
    private boolean s;

    public static final class a implements x.a {
        final /* synthetic */ z a;
        final /* synthetic */ Ref$IntRef b;
        final /* synthetic */ MovieEntity c;
        final /* synthetic */ Function0<Unit> d;

        a(z r1, Ref$IntRef r2, MovieEntity r3, Function0<Unit> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.opensource.svgaplayer.x.a
        public void onComplete() {
            Ref$IntRef r0 = this.b;
            int r1 = r0.element + 1;
            r0.element = r1;
            List<AudioEntity> r2 = this.c.audios;
            Intrinsics.checkNotNullExpressionValue(r2, "entity.audios");
            if (r1 < r2.size()) goto L6;
            this.d.invoke();
            return;
        }
    }

    public z(@NotNull MovieEntity r11, @NotNull File r12, int r13, int r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r11, "entity");
        Intrinsics.checkNotNullParameter(r12, "cacheDir");
        Intrinsics.checkNotNullParameter(r15, "uri");
        this.a = "SVGAVideoEntity";
        this.b = true;
        this.d = new com.opensource.svgaplayer.utils.e(0.0d, 0.0d, 0.0d, 0.0d);
        this.e = 15;
        this.g = r.m();
        this.h = r.m();
        this.k = new HashMap();
        this.l = new HashMap();
        this.m = new HashMap();
        this.p = r13;
        this.o = r14;
        this.q = r15;
        this.n = r12;
        this.c = r11;
        MovieParams r16 = r11.params;
        if (r16 == null) goto L17;
        N(r16);
    L17:
        E(r11);     // Catch: OutOfMemoryError -> L7 Throwable -> L9
    L11:
        I(r11);
        if (d.l() == true) goto L14;
        return;
    L14:
        if (d.a.p() == false) goto L20;
        this.r = new com.opensource.svgaplayer.trace.d(this);
        return;
    L20:
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public z(@NotNull JSONObject r11, @NotNull File r12, int r13, int r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r11, "json");
        Intrinsics.checkNotNullParameter(r12, "cacheDir");
        Intrinsics.checkNotNullParameter(r15, "uri");
        this.a = "SVGAVideoEntity";
        this.b = true;
        this.d = new com.opensource.svgaplayer.utils.e(0.0d, 0.0d, 0.0d, 0.0d);
        this.e = 15;
        this.g = r.m();
        this.h = r.m();
        this.k = new HashMap();
        this.l = new HashMap();
        this.m = new HashMap();
        this.p = r13;
        this.o = r14;
        this.q = r15;
        this.n = r12;
        JSONObject r16 = r11.optJSONObject("movie");
        if (r16 != null) goto L5;
        return;
    L5:
        M(r16);
        F(r11);     // Catch: Throwable -> L8 Exception -> L10
    L12:
        J(r11);
        if (d.l() == true) goto L15;
        return;
    L15:
        if (d.a.p() == false) goto L21;
        this.r = new com.opensource.svgaplayer.trace.d(this);
        return;
    L21:
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L12
    }

    private final void E(MovieEntity r8) {
        Map<String, ByteString> r9 = r8.images;
        if (r9 == null) goto L35;
        Set<Map.Entry<String, ByteString>> r10 = r9.entrySet();
        if (r10 == null) goto L35;
        Iterator<T> r11 = r10.iterator();
    L8:
        if (r11.hasNext() == false) goto L35;
        Map.Entry r0 = (Map.Entry) r11.next();
        byte[] r1 = ((ByteString) r0.getValue()).toByteArray();
        if (r1.length < 4) goto L8;
        List r2 = kotlin.collections.j.a0(r1, new IntRange(0, 3));
        if (((Number) r2.get(0)).byteValue() != 73) goto L19;
        if (((Number) r2.get(1)).byteValue() != 68) goto L19;
        if (((Number) r2.get(2)).byteValue() == 51) goto L8;
    L19:
        String r3 = ((ByteString) r0.getValue()).utf8();
        Object r4 = r0.getKey();
        Intrinsics.checkNotNullExpressionValue(r4, "entry.key");
        androidx.core.util.d<Bitmap, Integer> r5 = g(r1, l(r3, (String) r4));
        Integer r6 = null;
        if (r5 == null) goto L22;
        Bitmap r7 = r5.a;
    L23:
        if (r5 == null) goto L25;
        r6 = r5.b;
    L25:
        if (r7 == null) goto L8;
        if (d.n() == true) goto L28;
        HashMap<String, Bitmap> r12 = this.k;
        Object r13 = r0.getKey();
        Intrinsics.checkNotNullExpressionValue(r13, "entry.key");
        r12.put((String) r13, r7);
        goto L8
    L28:
        HashMap<String, Bitmap> r14 = this.k;
        Object r15 = r0.getKey();
        Intrinsics.checkNotNullExpressionValue(r15, "entry.key");
        r14.put((String) r15, r7);
        com.opensource.svgaplayer.recycle.d r16 = d.g();
        Intrinsics.e(r16);
        com.opensource.svgaplayer.bitmap.a r17 = com.opensource.svgaplayer.bitmap.a.c(r7, r16);
        if (r17 == null) goto L8;
        HashMap<String, com.opensource.svgaplayer.bitmap.a> r18 = this.l;
        Object r19 = r0.getKey();
        Intrinsics.checkNotNullExpressionValue(r19, "entry.key");
        Intrinsics.checkNotNullExpressionValue(r17, "it");
        r18.put((String) r19, r17);
        if (r6 == null) goto L8;
        int r20 = r6.intValue();
        HashMap<String, Integer> r21 = this.m;
        Object r22 = r0.getKey();
        Intrinsics.checkNotNullExpressionValue(r22, "entry.key");
        r21.put((String) r22, Integer.valueOf(r20));
        goto L8
    L22:
        r7 = null;
    L35:
        if (d.l() == true) goto L37;
        return;
    L37:
        if (d.a.p() == false) goto L65;
        com.opensource.svgaplayer.trace.d r23 = this.r;
        if (r23 == null) goto L66;
        String r24 = this.q;
        Bitmap r25 = t();
        long r26 = r();
        if (d.n() == false) goto L43;
        HashMap r27 = this.l;
    L44:
        r23.e(r24, r25, r26, r27.size());
        return;
    L43:
        r27 = this.k;
        goto L44
    L66:
        return;
    }

    private final void F(JSONObject r9) {
        JSONObject r10 = r9.optJSONObject("images");
        if (r10 != null) goto L5;
        return;
    L5:
        Iterator<String> r0 = r10.keys();
        Intrinsics.checkNotNullExpressionValue(r0, "imgJson.keys()");
    L7:
        if (r0.hasNext() == false) goto L30;
        String r2 = r0.next();
        String r1 = r10.get(r2).toString();
        Intrinsics.checkNotNullExpressionValue(r2, "imgKey");
        String r3 = l(r1, r2);
        if (r3.length() != 0) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == true) goto L13;
        String r5 = kotlin.text.h.J(r2, ".matte", "", false, 4, null);
        androidx.core.util.d<Bitmap, Integer> r6 = f(r3);
        Integer r7 = null;
        if (r6 == null) goto L17;
        Bitmap r8 = r6.a;
    L18:
        if (r6 == null) goto L20;
        r7 = r6.b;
    L20:
        if (r8 == null) goto L7;
        if (d.n() == true) goto L23;
        this.k.put(r5, r8);
        goto L7
    L23:
        com.opensource.svgaplayer.recycle.d r11 = d.g();
        Intrinsics.e(r11);
        com.opensource.svgaplayer.bitmap.a r12 = com.opensource.svgaplayer.bitmap.a.c(r8, r11);
        if (r12 == null) goto L7;
        HashMap<String, com.opensource.svgaplayer.bitmap.a> r13 = this.l;
        Intrinsics.checkNotNullExpressionValue(r12, "it");
        r13.put(r5, r12);
        if (r7 == null) goto L7;
        this.m.put(r5, Integer.valueOf(r7.intValue()));
        goto L7
    L17:
        r8 = null;
        goto L18
    L13:
        return;
    L11:
        r4 = false;
        goto L12
    L30:
        if (d.l() == true) goto L32;
        return;
    L32:
        if (d.a.p() == false) goto L55;
        com.opensource.svgaplayer.trace.d r14 = this.r;
        if (r14 == null) goto L56;
        String r15 = this.q;
        Bitmap r16 = t();
        long r17 = r();
        if (d.n() == false) goto L38;
        HashMap r18 = this.l;
    L39:
        r14.e(r15, r16, r17, r18.size());
        return;
    L38:
        r18 = this.k;
        goto L39
    L56:
        return;
    }

    private final void I(MovieEntity r5) {
        List<SpriteEntity> r6 = r5.sprites;
        if (r6 == null) goto L8;
        List<com.opensource.svgaplayer.entities.e> r0 = new ArrayList(r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L9;
        SpriteEntity r1 = (SpriteEntity) r7.next();
        Intrinsics.checkNotNullExpressionValue(r1, "it");
        r0.add(new com.opensource.svgaplayer.entities.e(r1));
    L9:
        this.g = r0;
        return;
    L8:
        r0 = r.m();
        goto L9
    }

    private final void J(JSONObject r6) {
        ArrayList r0 = new ArrayList();
        JSONArray r7 = r6.optJSONArray("sprites");
        if (r7 == null) goto L10;
        int r1 = 0;
        int r2 = r7.length();
    L5:
        if (r1 >= r2) goto L10;
        JSONObject r3 = r7.optJSONObject(r1);
        if (r3 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r3, "optJSONObject(i)");
        r0.add(new com.opensource.svgaplayer.entities.e(r3));
    L9:
        r1 = r1 + 1;
    L10:
        this.g = r.U0(r0);
    }

    private final void L(MovieEntity r5, Function0<Unit> r6, SVGAParser.c r7) {
        List<AudioEntity> r0 = r5.audios;
        if (r0 != null) goto L5;
    L17:
        r6.invoke();
        return;
    L5:
        if (r0.isEmpty() == true) goto L17;
        O(r5, r6);
        HashMap<String, File> r1 = j(r5);
        if (r1.size() != 0) goto L11;
        r6.invoke();
        return;
    L11:
        List<AudioEntity> r8 = r5.audios;
        Intrinsics.checkNotNullExpressionValue(r8, "entity.audios");
        ArrayList r2 = new ArrayList(r.w(r8, 10));
        Iterator<T> r9 = r8.iterator();
    L13:
        if (r9.hasNext() == false) goto L15;
        AudioEntity r3 = (AudioEntity) r9.next();
        Intrinsics.checkNotNullExpressionValue(r3, "audio");
        r2.add(h(r3, r1, r6, r7));
        goto L13
    L15:
        this.h = r2;
    }

    private final void M(JSONObject r14) {
        JSONObject r0 = r14.optJSONObject("viewBox");
        if (r0 == null) goto L5;
        this.d = new com.opensource.svgaplayer.utils.e(0.0d, 0.0d, r0.optDouble("width", 0.0d), r0.optDouble("height", 0.0d));
    L5:
        this.e = r14.optInt("fps", 20);
        this.f = r14.optInt("frames", 0);
    }

    private final void N(MovieParams r12) {
        Float r0 = r12.viewBoxWidth;
        float r1 = 0.0f;
        if (r0 == null) goto L5;
        float r2 = r0.floatValue();
    L6:
        double r7 = r2;
        Float r3 = r12.viewBoxHeight;
        if (r3 == null) goto L9;
        r1 = r3.floatValue();
    L9:
        this.d = new com.opensource.svgaplayer.utils.e(0.0d, 0.0d, r7, r1);
        Integer r4 = r12.fps;
        if (r4 != null) goto L12;
        int r5 = 20;
    L13:
        this.e = r5;
        Integer r13 = r12.frames;
        if (r13 != null) goto L16;
        int r14 = 0;
    L17:
        this.f = r14;
        return;
    L16:
        r14 = r13.intValue();
        goto L17
    L12:
        r5 = r4.intValue();
        goto L13
    L5:
        r2 = 0.0f;
        goto L6
    }

    private final void O(final MovieEntity r4, final Function0<Unit> r5) {
        final Ref$IntRef r0 = new Ref$IntRef();
        if (x.a.g() == false) goto L6;
        this.j = new a(this, r0, r4, r5);
        return;
    L6:
        this.i = m(r4);
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "pool_start");
        SoundPool r1 = this.i;
        if (r1 == null) goto L10;
        r1.setOnLoadCompleteListener(new y(r0, r4, r5));
        return;
    }

    private static final void P(Ref$IntRef r0, MovieEntity r1, Function0 r2, SoundPool r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r0, "$soundLoaded");
        Intrinsics.checkNotNullParameter(r1, "$entity");
        Intrinsics.checkNotNullParameter(r2, "$completionBlock");
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "pool_complete");
        int r6 = r0.element + 1;
        r0.element = r6;
        List<AudioEntity> r7 = r1.audios;
        Intrinsics.checkNotNullExpressionValue(r7, "entity.audios");
        if (r6 < r7.size()) goto L6;
        r2.invoke();
        return;
    }

    public static /* synthetic */ void a(Ref$IntRef r0, MovieEntity r1, Function0 r2, SoundPool r3, int r4, int r5) {
        P(r0, r1, r2, r3, r4, r5);
    }

    private final Bitmap d(String r4) {
        if (new File(r4).exists() == true) goto L7;
        return null;
    L7:
        return com.opensource.svgaplayer.bitmap.i.a.a(r4, this.p, this.o);
    }

    private final Bitmap e(byte[] r4, String r5) {
        Bitmap r6 = com.opensource.svgaplayer.bitmap.f.a.a(r4, this.p, this.o);
        if (r6 == null) goto L5;
        return r6;
    L5:
        return d(r5);
    }

    private final androidx.core.util.d<Bitmap, Integer> f(String r7) {
        File r0 = new File(r7);
        if (r0.exists() == true) goto L5;
        return null;
    L5:
        d r1 = d.a;
        com.opensource.svgaplayer.a r3 = r1.e();
        boolean r4 = false;
        if (r3 != null) goto L8;
    L10:
        if (r4 == false) goto L16;
        com.opensource.svgaplayer.bitmap.c r5 = r1.h();
        if (r5 == null) goto L16;
        com.opensource.svgaplayer.bitmap.c r2 = r1.h();
        Intrinsics.e(r2);
        androidx.core.util.d<Bitmap, Integer> r6 = r5.c(new com.opensource.svgaplayer.bitmap.e.b(r0, r2.i()), this.p, this.o);
        if (r6 == null) goto L16;
        return r6;
    L16:
        Bitmap r8 = d(r7);
        if (r8 != null) goto L19;
        return null;
    L19:
        return new androidx.core.util.d(r8, 1);
    L8:
        if (r3.a() != true) goto L10;
        r4 = true;
        goto L10
    }

    private final androidx.core.util.d<Bitmap, Integer> g(byte[] r6, String r7) {
        d r0 = d.a;
        com.opensource.svgaplayer.a r1 = r0.e();
        boolean r2 = false;
        if (r1 != null) goto L5;
    L7:
        if (r2 == false) goto L13;
        com.opensource.svgaplayer.bitmap.c r3 = r0.h();
        if (r3 == null) goto L13;
        androidx.core.util.d<Bitmap, Integer> r4 = r3.c(new com.opensource.svgaplayer.bitmap.e.a(r6), this.p, this.o);
        if (r4 == null) goto L13;
        return r4;
    L13:
        Bitmap r8 = e(r6, r7);
        if (r8 != null) goto L18;
        return null;
    L18:
        return new androidx.core.util.d(r8, 1);
    L5:
        if (r1.a() != true) goto L7;
        r2 = true;
        goto L7
    }

    private final com.opensource.svgaplayer.entities.a h(AudioEntity r19, HashMap<String, File> r20, Function0<Unit> r21, SVGAParser.c r22) {
        com.opensource.svgaplayer.entities.a r3 = new com.opensource.svgaplayer.entities.a(r19);
        Integer r4 = r19.startTime;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.intValue();
    L6:
        double r7 = r6;
        Integer r8 = r19.totalTime;
        if (r8 == null) goto L9;
        r5 = r8.intValue();
    L9:
        double r9 = r5;
        if (((int) r9) != 0) goto L12;
        return r3;
    L12:
        if (r22 == null) goto L19;
        ArrayList r0 = new ArrayList();
        Iterator<Map.Entry<String, File>> r10 = r20.entrySet().iterator();
    L15:
        if (r10.hasNext() == false) goto L17;
        r0.add(r10.next().getValue());
        goto L15
    L17:
        r22.a(r0);
        r21.invoke();
        return r3;
    L19:
        File r1 = r20.get(r19.audioKey);
        if (r1 == null) goto L38;
        FileInputStream r2 = new FileInputStream(r1);
        double r11 = r2.available();     // Catch: Throwable -> L32
        long r12 = (long) ((r7 / r9) * r11);     // Catch: Throwable -> L32
        x r13 = x.a;     // Catch: Throwable -> L32
        if (r13.g() == false) goto L26;
        Integer r14 = Integer.valueOf(r13.h(this.j, r2.getFD(), r12, (long) r11, 1));     // Catch: Throwable -> L32
    L25:
        r3.f(r14);     // Catch: Throwable -> L32
        Unit r15 = Unit.a;     // Catch: Throwable -> L32
        kotlin.io.b.a(r2, null);
        goto L38
    L26:
        SoundPool r16 = this.i;     // Catch: Throwable -> L32
        if (r16 == null) goto L29;
        r14 = Integer.valueOf(r16.load(r2.getFD(), r12, (long) r11, 1));     // Catch: Throwable -> L32
        goto L25
    L29:
        r14 = null;
    L32:
        th = move-exception;
        throw th;     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        kotlin.io.b.a(r2, th);
        throw th;
    L38:
        return r3;
    L5:
        r6 = 0;
        goto L6
    }

    private final File i(File r2, byte[] r3) {
        r2.createNewFile();
        FileOutputStream r0 = new FileOutputStream(r2);
        r0.write(r3);     // Catch: Throwable -> L6
        Unit r4 = Unit.a;     // Catch: Throwable -> L6
        kotlin.io.b.a(r0, null);
        return r2;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        kotlin.io.b.a(r0, th);
        throw th;
    }

    private final HashMap<String, File> j(MovieEntity r6) {
        HashMap<String, byte[]> r7 = k(r6);
        HashMap<String, File> r0 = new HashMap();
        if (r7.size() <= 0) goto L14;
        Iterator<Map.Entry<String, byte[]>> r8 = r7.entrySet().iterator();
    L6:
        if (r8.hasNext() == false) goto L14;
        Map.Entry<String, byte[]> r1 = r8.next();
        File r2 = SVGACache.a.a(r1.getKey());
        String r3 = r1.getKey();
        if (r2.exists() == false) goto L10;
        File r4 = r2;
    L11:
        if (r4 != null) goto L13;
        r4 = i(r2, r1.getValue());
    L13:
        r0.put(r3, r4);
        goto L6
    L10:
        r4 = null;
    L14:
        return r0;
    }

    private final HashMap<String, byte[]> k(MovieEntity r11) {
        HashMap<String, byte[]> r0 = new HashMap();
        Map<String, ByteString> r12 = r11.images;
        if (r12 == null) goto L26;
        Set<Map.Entry<String, ByteString>> r13 = r12.entrySet();
        if (r13 == null) goto L26;
        Iterator<T> r14 = r13.iterator();
    L8:
        if (r14.hasNext() == false) goto L26;
        Map.Entry r1 = (Map.Entry) r14.next();
        String r2 = (String) r1.getKey();
        byte[] r3 = ((ByteString) r1.getValue()).toByteArray();
        if (r3.length < 4) goto L8;
        List r4 = kotlin.collections.j.a0(r3, new IntRange(0, 3));
        if (((Number) r4.get(0)).byteValue() != 73) goto L20;
        if (((Number) r4.get(1)).byteValue() != 68) goto L20;
        if (((Number) r4.get(2)).byteValue() != 51) goto L20;
    L18:
        Intrinsics.checkNotNullExpressionValue(r2, "imageKey");
        r0.put(r2, r3);
    L20:
        if (((Number) r4.get(0)).byteValue() != (-1)) goto L8;
        if (((Number) r4.get(1)).byteValue() != (-5)) goto L8;
        if (((Number) r4.get(2)).byteValue() != (-108)) goto L8;
    L26:
        return r0;
    }

    private final String l(String r6, String r7) {
        String r8 = this.n.getAbsolutePath() + '/' + r6;
        String r0 = r8 + ".png";
        String r9 = this.n.getAbsolutePath() + '/' + r7 + ".png";
        if (new File(r8).exists() == false) goto L6;
        return r8;
    L6:
        if (new File(r0).exists() == false) goto L9;
        return r0;
    L9:
        if (new File(r9).exists() == true) goto L14;
        return "";
    L14:
        return r9;
    }

    private final SoundPool m(MovieEntity r4) {
        AudioAttributes r0 = new AudioAttributes.Builder().setUsage(1).build();     // Catch: Exception -> L4
        SoundPool.Builder r1 = new SoundPool.Builder().setAudioAttributes(r0);     // Catch: Exception -> L4
        List<AudioEntity> r5 = r4.audios;     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r5, "entity.audios");     // Catch: Exception -> L4
        return r1.setMaxStreams(kotlin.ranges.l.f(12, r5.size())).build();
    L4:
        e = move-exception;
        com.opensource.svgaplayer.utils.log.d.d(this.a, e);
        return null;
    }

    private final Bitmap t() {
        if (d.n() == false) goto L8;
        Collection<com.opensource.svgaplayer.bitmap.a> r0 = this.l.values();
        Intrinsics.checkNotNullExpressionValue(r0, "bitmapResourceMap.values");
        com.opensource.svgaplayer.bitmap.a r1 = (com.opensource.svgaplayer.bitmap.a) r.i0(r0);
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.b();
    L8:
        Collection<Bitmap> r2 = this.k.values();
        Intrinsics.checkNotNullExpressionValue(r2, "imageMap.values");
        return (Bitmap) r.i0(r2);
    }

    @NotNull
    public final String A() {
        return this.q;
    }

    @NotNull
    public final com.opensource.svgaplayer.utils.e B() {
        return this.d;
    }

    public final boolean C() {
        List<com.opensource.svgaplayer.entities.a> r0 = this.h;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        return !r1;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L10
    }

    public final boolean D() {
        return this.s;
    }

    public final void G(@NotNull Function0<Unit> r2, @Nullable SVGAParser.c r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        MovieEntity r0 = this.c;
        if (r0 != null) goto L5;
        r2.invoke();
        return;
    L5:
        Intrinsics.e(r0);
        L(r0, r2, r3);
    }

    public final void H(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        SoundPool r0 = this.i;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        this.i = null;
        this.h = r.m();
        r2.invoke();
    }

    public final void K(boolean r1) {
        this.b = r1;
    }

    public final void b() {
        this.s = true;
        if (x.a.g() == false) goto L11;
        Iterator<T> r0 = this.h.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        Integer r2 = ((com.opensource.svgaplayer.entities.a) r0.next()).c();
        if (r2 == null) goto L6;
        int r3 = r2.intValue();
        x.a.n(r3);
        goto L6
    L10:
        this.j = null;
    L11:
        SoundPool r1 = this.i;
        if (r1 == null) goto L14;
        r1.release();
    L14:
        this.i = null;
        this.h = r.m();
        this.g = r.m();
        this.k.clear();
        Collection<com.opensource.svgaplayer.bitmap.a> r4 = this.l.values();
        Intrinsics.checkNotNullExpressionValue(r4, "bitmapResourceMap.values");
        Iterator<T> r5 = r4.iterator();
    L16:
        if (r5.hasNext() == false) goto L18;
        ((com.opensource.svgaplayer.bitmap.a) r5.next()).a();
        goto L16
    L18:
        this.l.clear();
    }

    public final void c() {
        if (x.a.g() == false) goto L11;
        Iterator<T> r0 = this.h.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        Integer r2 = ((com.opensource.svgaplayer.entities.a) r0.next()).c();
        if (r2 == null) goto L6;
        int r3 = r2.intValue();
        x.a.n(r3);
        goto L6
    L10:
        this.j = null;
    L11:
        SoundPool r1 = this.i;
        if (r1 == null) goto L14;
        r1.release();
    L14:
        this.i = null;
    }

    public final boolean n() {
        return this.b;
    }

    @NotNull
    public final List<com.opensource.svgaplayer.entities.a> o() {
        return this.h;
    }

    @Nullable
    public final Bitmap p(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "key");
        if (d.n() == false) goto L11;
        if (this.l.containsKey(r3) == false) goto L14;
        com.opensource.svgaplayer.bitmap.a r4 = this.l.get(r3);
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.b();
    L14:
        return null;
    L11:
        if (this.k.containsKey(r3) == false) goto L14;
        return this.k.get(r3);
    }

    public final int q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Integer r3 = this.m.get(r2);
        if (r3 != null) goto L6;
        return 1;
    L6:
        return r3.intValue();
    }

    public final int r() {
        int r1 = 0;
        if (d.n() == false) goto L8;
        Collection<com.opensource.svgaplayer.bitmap.a> r0 = this.l.values();
        Intrinsics.checkNotNullExpressionValue(r0, "bitmapResourceMap.values");
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L12;
        r1 = r1 + ((com.opensource.svgaplayer.bitmap.a) r2.next()).getSize();
    L12:
        return r1;
    L8:
        Set<Map.Entry<String, Bitmap>> r3 = this.k.entrySet();
        Intrinsics.checkNotNullExpressionValue(r3, "imageMap.entries");
        Iterator<T> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        r1 = r1 + com.opensource.svgaplayer.utils.g.d((Bitmap) ((Map.Entry) r4.next()).getValue());
        goto L10
    }

    public final int s() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "SVGAVideoEntity(mUri='" + this.q + "',mFrameHeight=" + this.o + ", mFrameWidth=" + this.p + ", cacheDir=" + this.n + ')';
    }

    public final int u() {
        return this.o;
    }

    public final int v() {
        return this.p;
    }

    public final int w() {
        return this.f;
    }

    @Nullable
    public final com.opensource.svgaplayer.trace.d x() {
        return this.r;
    }

    @Nullable
    public final SoundPool y() {
        return this.i;
    }

    @NotNull
    public final List<com.opensource.svgaplayer.entities.e> z() {
        return this.g;
    }
}
