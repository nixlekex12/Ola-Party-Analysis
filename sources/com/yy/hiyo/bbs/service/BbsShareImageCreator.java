package com.yy.hiyo.bbs.service;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class BbsShareImageCreator {

    @NotNull
    private final String a;

    @NotNull
    private final BbsShareCardType b;
    private final int c;
    private final int d;

    @NotNull
    private final String e;
    private final String f;

    @NotNull
    private final String g;

    @NotNull
    private final kotlin.j h;
    private l0 i;
    private final YYTextView j;

    @Nullable
    private final YYTextView k;

    @Nullable
    private final YYTextView l;

    @Nullable
    private final YYTextView m;

    @Nullable
    private final CircleImageView n;

    @Nullable
    private final CircleImageView o;

    @Nullable
    private final CircleImageView p;
    private final RecycleImageView q;

    @Nullable
    private final YYTextView r;

    @Nullable
    private final RecycleImageView s;
    private final YYConstraintLayout t;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BbsShareCardType.values().length];
            r0[BbsShareCardType.TAG.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[BbsShareCardType.POST_TEXT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[BbsShareCardType.POST_MEDIA.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[BbsShareCardType.POST_IMAGE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ BbsShareImageCreator a;

        public b(BbsShareImageCreator r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l0 r0 = BbsShareImageCreator.b(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("taskCounter");
            r0 = null;
        L5:
            r0.a();
        }
    }

    public static final class c implements com.yy.base.imageloader.g.f {
        final /* synthetic */ String a;
        final /* synthetic */ BbsShareImageCreator b;

        c(String r1, BbsShareImageCreator r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            com.yy.base.logger.m.l("BbsShareService.ShareImageCreator", "loadCover onResourceReady " + this.a, new Object[0]);
            l0 r4 = BbsShareImageCreator.b(this.b);
            if (r4 != null) goto L5;
            Intrinsics.x("taskCounter");
            r4 = null;
        L5:
            r4.a();
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.base.logger.m.c("BbsShareService.ShareImageCreator", "loadCover onLoadFailed " + this.a, r4, new Object[0]);
            l0 r5 = BbsShareImageCreator.b(this.b);
            if (r5 != null) goto L5;
            Intrinsics.x("taskCounter");
            r5 = null;
        L5:
            r5.a();
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public static final class d implements com.yy.appbase.service.oos.b {
        final /* synthetic */ BbsShareImageCreator a;
        final /* synthetic */ long b;
        final /* synthetic */ Function2<String, String, Unit> c;
        final /* synthetic */ Ref$ObjectRef<String> d;
        final /* synthetic */ String e;

        /* JADX WARN: Multi-variable type inference failed */
        d(BbsShareImageCreator r1, long r2, Function2<? super String, ? super String, Unit> r4, Ref$ObjectRef<String> r5, String r6) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r9, int r10, @Nullable Exception r11) {
            com.yy.base.logger.m.c("BbsShareService.ShareImageCreator", "onFailure " + r10, r11, new Object[0]);
            BbsShareImageCreator.d(this.a, "upload_image", 2, "Error!Code:" + r10 + ' ' + r11, System.currentTimeMillis() - this.b);
            this.c.invoke(this.d.element, this.e);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@NotNull UploadObjectRequest r10) {
            Intrinsics.checkNotNullParameter(r10, "request");
            com.yy.base.logger.m.l("BbsShareService.ShareImageCreator", "saveAndUploadImage onSuccess " + r10.mUrl, new Object[0]);
            BbsShareImageCreator.d(this.a, "upload_image", 1, "", System.currentTimeMillis() - this.b);
            Function2<String, String, Unit> r0 = this.c;
            String r1 = this.d.element;
            String r11 = r10.mUrl;
            Intrinsics.checkNotNullExpressionValue(r11, "request.mUrl");
            r0.invoke(r1, r11);
        }
    }

    public BbsShareImageCreator(@NotNull String r2, @NotNull BbsShareCardType r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "type");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        String r6 = x1.v(CommonExtensionsKt.d(320).intValue(), CommonExtensionsKt.d(160).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r6, "getThumbnailPostfixPx(32…2Px(), 160.dp2Px(), true)");
        this.e = r6;
        this.f = x1.s(158);
        String r7 = x1.j(75);
        Intrinsics.checkNotNullExpressionValue(r7, "getCircleThumbnailPostfi…ils.THUMBNAIL_SMALL_SIZE)");
        this.g = r7;
        this.h = kotlin.k.b(new BbsShareImageCreator$imageGenView$2(this));
        this.j = (YYTextView) g().findViewById(R.id.title);
        this.k = (YYTextView) g().findViewById(R.id.subTitle);
        this.l = (YYTextView) g().findViewById(R.id.nickName);
        this.m = (YYTextView) g().findViewById(R.id.userVid);
        this.n = (CircleImageView) g().findViewById(R.id.avatarA);
        this.o = (CircleImageView) g().findViewById(R.id.avatarB);
        this.p = (CircleImageView) g().findViewById(R.id.avatarC);
        this.q = (RecycleImageView) g().findViewById(R.id.cover);
        this.r = (YYTextView) g().findViewById(R.id.numIndicator);
        this.s = (RecycleImageView) g().findViewById(R.id.iconPlay);
        this.t = (YYConstraintLayout) g().findViewById(R.id.contentLayout);
    }

    public static final /* synthetic */ void a(BbsShareImageCreator r0, boolean r1, String r2, Function2 r3) {
        r0.f(r1, r2, r3);
    }

    public static final /* synthetic */ l0 b(BbsShareImageCreator r0) {
        return r0.i;
    }

    public static final /* synthetic */ BbsShareCardType c(BbsShareImageCreator r0) {
        return r0.b;
    }

    public static final /* synthetic */ void d(BbsShareImageCreator r0, String r1, int r2, String r3, long r4) {
        r0.j(r1, r2, r3, r4);
    }

    private final void f(boolean r7, String r8, Function2<? super String, ? super String, Unit> r9) {
        Bitmap r0 = com.yy.base.imageloader.q.d(this.t, Bitmap.Config.RGB_565);
        float r2 = Math.min(2.0f, Math.max(600.0f / Math.max(r0.getHeight(), r0.getWidth()), 1.0f));
        com.yy.base.logger.m.l("BbsShareService.ShareImageCreator", "convertToBitmap scale " + r2, new Object[0]);
        if (r2 <= 1.0f) goto L5;
        Bitmap r1 = com.yy.base.memoryrecycle.b.f(r0, (int) (r0.getWidth() * r2), (int) (r0.getHeight() * r2), true);
    L7:
        if (Intrinsics.c(r1, r0) == true) goto L9;
        r0.recycle();
    L9:
        Intrinsics.checkNotNullExpressionValue(r1, "resultBmp");
        k(r7, r1, r8, r9);
        return;
    L5:
        r1 = r0;
        goto L7
    }

    private final View g() {
        Object r0 = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-imageGenView>(...)");
        return (View) r0;
    }

    private final void h(RecycleImageView r1, String r2, int r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        com.yy.base.imageloader.g.s0(r1, r2).h(r3).v(new c(r2, this)).m();
    }

    static /* synthetic */ void i(BbsShareImageCreator r0, RecycleImageView r1, String r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = R.drawable.yylite_launcher;
    L5:
        r0.h(r1, r2, r3);
    }

    private final void j(String r7, int r8, String r9, long r10) {
        BbsShareCardType r0 = this.b;
        int r1 = a.a[r0.ordinal()];
        int r2 = 2;
        if (r1 == 2) goto L9;
        if (r1 != 3) goto L6;
        r2 = 1;
    L10:
        BbsShareCardType r3 = this.b;
        BbsShareCardType r4 = BbsShareCardType.TAG;
        String r5 = "";
        if (r3 != r4) goto L13;
        String r6 = this.a;
    L14:
        if (r3 == r4) goto L17;
        r5 = this.a;
    L17:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "bbs_share_result_detail").p("post_id", r5).p("tag_id", r6).p("share_content_type", String.valueOf(r2)).p("share_platform", String.valueOf(this.d)).p("share_step", r7).p("step_result_code", String.valueOf(r8)).p("step_result_msg", r9).p("share_abtest", String.valueOf(com.yy.appbase.abtest.newab.a.d)).p("step_spend_time", String.valueOf(r10)));
        return;
    L13:
        r6 = "";
        goto L14
    L6:
        if (r1 == 4) goto L10;
    L9:
        r2 = 3;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18, types: [T, java.lang.String] */
    private final void k(boolean r15, Bitmap r16, String r17, Function2<? super String, ? super String, Unit> r18) {
        com.yy.base.logger.m.l("BbsShareService.ShareImageCreator", "saveAndUploadImage " + r16.getWidth() + " x " + r16.getHeight(), new Object[0]);     // Catch: Exception -> L8
        String r0 = "bbs_share_" + Math.abs(r17.hashCode()) + '_' + System.currentTimeMillis() + ".jpg";     // Catch: Exception -> L8
        ByteArrayOutputStream r4 = new ByteArrayOutputStream(r16.getByteCount());     // Catch: Exception -> L8
        r16.compress(Bitmap.CompressFormat.JPEG, 80, r4);     // Catch: Exception -> L8
        r16.recycle();     // Catch: Exception -> L8
        byte[] r5 = r4.toByteArray();     // Catch: Exception -> L8
        r4.flush();     // Catch: Exception -> L8
        r4.close();     // Catch: Exception -> L8
        Ref$ObjectRef r11 = new Ref$ObjectRef();     // Catch: Exception -> L8
        r11.element = "";     // Catch: Exception -> L8
        if (r15 == false) goto L6;
        r11.element = com.yy.base.utils.filestorage.b.l().u().getAbsolutePath() + File.separator + r0;     // Catch: Exception -> L8
        w1.O0(new File((String) r11.element), r5, 0, r5.length);     // Catch: Exception -> L8
    L6:
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).Ed(r0, r5, new d(this, System.currentTimeMillis(), r18, r11, r17));     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("BbsShareService.ShareImageCreator", "saveAndUploadImage fail", e, new Object[0]);
        r18.invoke("", r17);
        j("upload_image", 2, "Error! " + e, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    public final void e(final boolean r22, @NotNull final String r23, @NotNull String r24, @NotNull String r25, @NotNull String r26, @NotNull String[] r27, @NotNull final Function2<? super String, ? super String, Unit> r28) {
        Intrinsics.checkNotNullParameter(r23, "cover");
        Intrinsics.checkNotNullParameter(r24, "title");
        Intrinsics.checkNotNullParameter(r25, "subTitle");
        Intrinsics.checkNotNullParameter(r26, "vid");
        Intrinsics.checkNotNullParameter(r27, "avatars");
        Intrinsics.checkNotNullParameter(r28, "next");
        com.yy.base.logger.m.l("BbsShareService.ShareImageCreator", "buildTagImage id " + this.a + ',' + r23 + ',' + r24 + ',' + r25 + ',' + kotlin.collections.j.U(r27, ",\n", null, null, 0, null, null, 62, null), new Object[0]);
        final long r14 = System.currentTimeMillis();
        this.i = new l0(r27.length + 1, new BbsShareImageCreator$buildImage$1(this, r22, r23, r28, r14));
        g().measure(0, 0);     // Catch: Exception -> L78
        g().layout(0, 0, g().getMeasuredWidth(), g().getMeasuredHeight());     // Catch: Exception -> L78
        this.j.setText(r24);     // Catch: Exception -> L78
        YYTextView r0 = this.k;     // Catch: Exception -> L78
        if (r0 == null) goto L7;
        r0.setText(r25);     // Catch: Exception -> L78
    L7:
        YYTextView r1 = this.l;     // Catch: Exception -> L78
        if (r1 == null) goto L12;
        r1.setText(r25);     // Catch: Exception -> L78
    L12:
        if (r26.length() <= 0) goto L14;
        boolean r4 = true;
    L15:
        if (r4 == false) goto L23;
        YYTextView r2 = this.m;     // Catch: Exception -> L78
        if (r2 == null) goto L20;
        r2.setText("ID:" + r26);     // Catch: Exception -> L78
    L20:
        YYTextView r3 = this.m;     // Catch: Exception -> L78
        if (r3 == null) goto L26;
        com.yy.weight.extensions.k.Y(r3);     // Catch: Exception -> L78
    L26:
        BbsShareCardType r5 = this.b;     // Catch: Exception -> L78
        int r6 = a.a;     // Catch: Exception -> L78
        ?? r7 = r6[r5.ordinal()];     // Catch: Exception -> L78
        ?? r10 = 1;
        r10 = 1;
        if (r7 == 1) goto L69;
        if (r7 != 2) goto L30;
        r10 = r23;
        this.q.setBackgroundResource(R.drawable.bbs_share_post_text);     // Catch: Exception -> L76
        com.yy.base.taskexecutor.u.X(new b(this), 0);     // Catch: Exception -> L76
        CircleImageView r8 = this.n;     // Catch: Exception -> L76
        StringBuilder r9 = new StringBuilder();     // Catch: Exception -> L76
        r9.append((String) kotlin.collections.j.L(r27, 0));     // Catch: Exception -> L76
        r9.append(this.g);     // Catch: Exception -> L76
        BbsShareImageCreator r11 = this;
        i(r11, r8, r9.toString(), 0, 4, null);     // Catch: Exception -> L76
        r6 = r11;
    L88:
        return;
    L30:
        if (r7 != 3) goto L32;
        String r12 = r23;
        CircleImageView r13 = this.n;     // Catch: Exception -> L76
        StringBuilder r15 = new StringBuilder();     // Catch: Exception -> L76
        r15.append((String) kotlin.collections.j.L(r27, 0));     // Catch: Exception -> L76
        r15.append(this.g);     // Catch: Exception -> L76
        i(this, r13, r15.toString(), 0, 4, null);     // Catch: Exception -> L76
        RecycleImageView r16 = this.q;     // Catch: Exception -> L76
        String r17 = r12 + this.f;     // Catch: Exception -> L76
        h(r16, r17, R.drawable.bbs_share_post_text);     // Catch: Exception -> L76
        YYTextView r18 = this.r;     // Catch: Exception -> L76
        if (r18 == null) goto L62;
        com.yy.weight.extensions.k.E(r18);     // Catch: Exception -> L76
    L62:
        RecycleImageView r19 = this.s;     // Catch: Exception -> L76
        r6 = r17;
        r10 = r12;
        if (r19 == null) goto L88;
        com.yy.weight.extensions.k.Y(r19);     // Catch: Exception -> L76
        r6 = r17;
        r10 = r12;
        goto L88
    L32:
        if (r7 != 4) goto L91;
        CircleImageView r20 = this.n;     // Catch: Exception -> L78
        StringBuilder r21 = new StringBuilder();     // Catch: Exception -> L78
        r6 = 0;
        r21.append((String) kotlin.collections.j.L(r27, 0));     // Catch: Exception -> L78
        r21.append(this.g);     // Catch: Exception -> L78
        i(this, r20, r21.toString(), 0, 4, null);     // Catch: Exception -> L78
        RecycleImageView r29 = this.q;     // Catch: Exception -> L78
        StringBuilder r30 = new StringBuilder();     // Catch: Exception -> L78
        r30.append(r23);     // Catch: Exception -> L76
        r30.append(this.f);     // Catch: Exception -> L76
        h(r29, r30.toString(), R.drawable.bbs_share_post_text);     // Catch: Exception -> L76
        if (this.c < 1) goto L48;
        YYTextView r31 = this.r;     // Catch: Exception -> L76
        if (r31 == null) goto L45;
        r31.setText("1/" + this.c);     // Catch: Exception -> L76
    L45:
        YYTextView r32 = this.r;     // Catch: Exception -> L76
        if (r32 == null) goto L51;
        com.yy.weight.extensions.k.Y(r32);     // Catch: Exception -> L76
    L51:
        RecycleImageView r33 = this.s;     // Catch: Exception -> L76
        if (r33 == null) goto L92;
        com.yy.weight.extensions.k.E(r33);     // Catch: Exception -> L76
        return;
    L92:
        return;
    L48:
        YYTextView r34 = this.r;     // Catch: Exception -> L76
        if (r34 == null) goto L51;
        com.yy.weight.extensions.k.E(r34);     // Catch: Exception -> L76
    L54:
        e = e;
        r10 = r23;
    L81:
        com.yy.base.logger.m.c("BbsShareService.ShareImageCreator", "build image error ", e, new Object[r6]);
        r28.invoke("", r10);
        return;
    L91:
        return;
    L69:
        String r110 = r23;
        CircleImageView r35 = this.n;     // Catch: Exception -> L76
        StringBuilder r36 = new StringBuilder();     // Catch: Exception -> L76
        r36.append((String) kotlin.collections.j.L(r27, 0));     // Catch: Exception -> L76
        r36.append(this.g);     // Catch: Exception -> L76
        i(this, r35, r36.toString(), 0, 4, null);     // Catch: Exception -> L76
        i(this, this.o, ((String) kotlin.collections.j.L(r27, 1)) + this.g, 0, 4, null);     // Catch: Exception -> L76
        i(this, this.p, ((String) kotlin.collections.j.L(r27, 2)) + this.g, 0, 4, null);     // Catch: Exception -> L76
        RecycleImageView r37 = this.q;     // Catch: Exception -> L76
        String r38 = r110 + this.e;     // Catch: Exception -> L76
        h(r37, r38, R.drawable.bbs_share_post_text);     // Catch: Exception -> L76
        r6 = r38;
        r10 = r110;
    L76:
        e = e;
    L80:
        r6 = 0;
    L74:
        e = e;
        goto L81
    L23:
        YYTextView r39 = this.m;     // Catch: Exception -> L78
        if (r39 == null) goto L26;
        com.yy.weight.extensions.k.E(r39);     // Catch: Exception -> L78
        goto L26
    L14:
        r4 = false;
    L78:
        e = e;
        r10 = r23;
        goto L80
    }
}
