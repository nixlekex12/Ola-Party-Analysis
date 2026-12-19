package com.yy.hiyo.mixmodule.feedback.request.builder;

import com.hiyo.grace.Grace;
import com.hiyo.grace.h;
import com.hiyo.grace.r1;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.HttpUtil;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackInfoValue;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.UploadRequestInfo;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FeedbackUploadFilePost implements f {

    @Nullable
    private final Grace a;
    private final long b;

    @NotNull
    private final String c;

    @DontProguardClass
    public static final class MediaData {

        @NotNull
        private String image;

        @NotNull
        private String video;

        public MediaData() {
            this.image = "";
            this.video = "";
        }

        @NotNull
        public final String getImage() {
            return this.image;
        }

        @NotNull
        public final String getVideo() {
            return this.video;
        }

        public final void setImage(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.image = r2;
        }

        public final void setVideo(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.video = r2;
        }
    }

    public static final class a implements h<String> {
        final /* synthetic */ FeedbackUploadFilePost a;
        final /* synthetic */ g b;
        final /* synthetic */ Ref$IntRef c;

        a(FeedbackUploadFilePost r1, g r2, Ref$IntRef r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<String> r3, @Nullable Throwable r4) {
            m.c(FeedbackUploadFilePost.c(this.a), "onFailure", r4, new Object[0]);
            this.c.element += com.yy.base.utils.network.g.s(r4);
            this.b.a(this.c.element, r4);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<String> r3, @Nullable r1<String> r4) {
            String r5 = FeedbackUploadFilePost.c(this.a);
            StringBuilder r0 = new StringBuilder();
            r0.append("onResponse: ");
            if (r4 == null) goto L5;
            String r6 = r4.c();
        L6:
            r0.append(r6);
            m.b(r5, r0.toString(), new Object[0]);
            this.b.a(this.c.element, null);
            return;
        L5:
            r6 = null;
            goto L6
        }
    }

    public FeedbackUploadFilePost(@Nullable Grace r1, long r2) {
        this.a = r1;
        this.b = r2;
        this.c = "FeedbackUploadFilePost";
    }

    public static /* synthetic */ void b(g r0, Ref$IntRef r1, FeedbackUploadFilePost r2, String r3, Map r4, File r5) {
        d(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ String c(FeedbackUploadFilePost r0) {
        return r0.c;
    }

    private static final void d(g r2, Ref$IntRef r3, FeedbackUploadFilePost r4, String r5, Map r6, File r7) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        Intrinsics.checkNotNullParameter(r3, "$code");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$url");
        Intrinsics.checkNotNullParameter(r6, "$params");
        r2.b(r3.element);
        HttpUtil.postFile().newGrace(r4.a).url(r5).parts(r6).connectTimeout(r4.b).readTimeout(r4.b).writeTimeout(r4.b).header(j0.e(new Pair("country", SystemUtils.e()))).file(r7, "file").execute(new a(r4, r2, r3));
    }

    @Override // com.yy.hiyo.mixmodule.feedback.request.builder.f
    public void a(@NotNull final String r16, @Nullable final File r17, @NotNull UploadRequestInfo r18, @NotNull final g r19) {
        Intrinsics.checkNotNullParameter(r16, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r18, "info");
        Intrinsics.checkNotNullParameter(r19, "callback");
        final Ref$IntRef r4 = new Ref$IntRef();
        r4.element = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        MediaData r1 = new MediaData();
        if (r.e(r18.mImagePath) == true) goto L8;
        String r2 = r18.mImagePath;
        Intrinsics.checkNotNullExpressionValue(r2, "info.mImagePath");
        Locale r8 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r8, "getDefault()");
        String r3 = r2.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase(locale)");
        if (kotlin.text.h.P(r3, "http", false, 2, null) == false) goto L8;
        String r5 = r18.mImagePath;
        Intrinsics.checkNotNullExpressionValue(r5, "info.mImagePath");
        r1.setImage(r5);
    L8:
        if (r.e(r18.mVideoPath) == true) goto L10;
        String r6 = r18.mVideoPath;
        Intrinsics.checkNotNullExpressionValue(r6, "info.mVideoPath");
        r1.setVideo(r6);
    L10:
        final LinkedHashMap r7 = new LinkedHashMap();
        String r0 = new FeedbackInfoValue(r18.mFeedbackMsg, r18.mAppId, r18.mContactInfo, null, com.yy.base.utils.json.a.o(r1), r18.uid).toString();
        Intrinsics.checkNotNullExpressionValue(r0, "FeedbackInfoValue(info.m…ta), info.uid).toString()");
        r7.put("nyy", FeedbackAes.a(r0));
        if (r17 != null) goto L13;
    L15:
        u.W(new e(r19, r4, this, r16, r7, r17));
        return;
    L13:
        if (w1.j0(r17.getAbsolutePath()) == false) goto L15;
        r4.element = 0;
        goto L15
    }

    @Override // com.yy.hiyo.mixmodule.feedback.request.builder.f
    public int type() {
        return 2;
    }
}
