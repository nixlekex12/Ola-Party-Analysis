package com.yy.hiyo.bbs.bussiness.publish;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.BBSDraftDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.base.PostDefine$PublishType;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.PostPublishUtil;
import com.yy.hiyo.bbs.bussiness.publish.preset.BbsPresetTask;
import com.yy.hiyo.bbs.bussiness.publish.preview.PhotoPreviewWindow;
import com.yy.hiyo.bbs.bussiness.tag.TagPublishPostDialog;
import com.yy.hiyo.bbs.widget.MentionEditText;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.iplocation.GetClientIPRes;
import net.ihago.base.srv.iplocation.IPInfo;
import net.ihago.bbs.srv.entity.EProduceMode;
import net.ihago.inform.srv.mgr.PunishType;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PublishBBSController extends com.yy.framework.core.k implements com.yy.hiyo.bbs.bussiness.publish.a, com.yy.hiyo.bbs.base.callback.m, Serializable {
    private boolean isPendLoadWindow;
    private int jumpToolPageTab;

    @NotNull
    private String mActivityId;
    private int mAtFrom;

    @NotNull
    private String mAtNick;
    private int mAtType;
    private long mAtUid;

    @NotNull
    private ArrayList<com.yy.hiyo.bbs.base.bean.a> mAtUserList;

    @NotNull
    private String mAudioPath;
    private boolean mBackSquare;

    @NotNull
    private ArrayList<String> mChannelIdList;
    private boolean mCheckDouble;

    @NotNull
    private String mCityName;

    @NotNull
    private final com.yy.base.callback.a<com.yy.hiyo.bbs.base.bean.b> mConfigCallback;

    @NotNull
    private Set<PostDefine$PublishType> mContentTypes;

    @NotNull
    private String mCoverPath;
    private int mCoverTimeStamp;
    private boolean mDeleteVideo;
    private boolean mEnableChangeTag;

    @Nullable
    private Map<String, ? extends Object> mExtraPublishToolArguments;
    private boolean mFromDraft;
    private int mFromType;
    private boolean mHideSyncChannelIcon;

    @NotNull
    private List<? extends Object> mHotTagList;

    @NotNull
    private com.yy.hiyo.bbs.base.callback.e mIGetPermissionCallback;
    private boolean mIsDeeplinkToPublish;
    private boolean mIsMaxPhotoSize;
    private float mLat;

    @NotNull
    private final g mListener;
    private float mLng;

    @NotNull
    private final String mLocalMtvTagId;
    private boolean mLocationConfigClose;
    private boolean mLocationShow;

    @Nullable
    private Function1<? super com.yy.hiyo.bbs.h1, Unit> mMsgCallback;
    private boolean mNeedPopWithoutVideo;

    @NotNull
    private List<Object> mPhotoEntityList;

    @NotNull
    private List<com.yy.base.image.compress.a> mPhotoInfos;

    @NotNull
    private List<String> mPhotoList;

    @Nullable
    private PhotoPreviewWindow mPhotoPreviewWindow;

    @NotNull
    private List<com.yy.base.image.compress.a> mPhotoSizeInfos;

    @NotNull
    private final h mPostPermissionDialog;

    @Nullable
    private String mPreSetMediaInfo;
    private int mProduceMode;
    private int mPublishSyncMethod;
    private int mPublishVisiblity;
    private volatile boolean mPublishing;

    @NotNull
    private String mRequestingKeywordTag;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.r0 mRoomPostBean;
    private int mServiceAtType;

    @NotNull
    private String mSongIdMtv;

    @NotNull
    private String mSongName;

    @Nullable
    private TagBean mTagBean;

    @NotNull
    private List<? extends Object> mTagList;
    private boolean mTempVideoFile;
    private boolean mTempVideoPendingPublish;
    private int mUserRole;
    private int mVideoBitrate;

    @Nullable
    private String mVideoCodec;
    private int mVideoDuration;
    private long mVideoFrom;
    private int mVideoHeight;

    @NotNull
    private String mVideoPath;
    private int mVideoWidth;

    @Nullable
    private PublishWindow mWindow;
    private boolean mWindowShown;
    private final String tipsImgVideoEmpty;

    public static final class a implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ PublishBBSController a;
        final /* synthetic */ String b;

        a(PublishBBSController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r6) {
            Intrinsics.checkNotNullParameter(r6, "tagBean");
            PublishBBSController.access$setMTagBean$p(this.a, r6);
            TagBean r0 = PublishBBSController.access$getMTagBean$p(this.a);
            if (r0 == null) goto L12;
            PublishBBSController r1 = this.a;
            if (r0.isAvailable() == true) goto L10;
            if (r0.isOperationalTag() == false) goto L10;
        L11:
            PublishBBSController.access$setMTagBean$p(r1, null);
            PublishBBSController.access$setMEnableChangeTag$p(r1, true);
        L10:
            if (com.yy.base.utils.r.e(r0.getMText()) == true) goto L11;
        L12:
            com.yy.base.logger.m.l("PublishBBSController", "getTagInfo " + this.b + " = " + r6.getMText(), new Object[0]);
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            com.yy.base.logger.m.w("PublishBBSController", "getTagInfo error", new Object[0]);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetClientIPRes> {
        final /* synthetic */ PublishBBSController g;

        b(PublishBBSController r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetClientIPRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetClientIPRes) r1, r2, r4);
        }

        public void x(@NotNull GetClientIPRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L6;
            PublishBBSController.access$updateLocationInfoFromIp(this.g, r2.info);
            return;
        }
    }

    public static final class c implements com.yy.base.imageloader.g.d {
        final /* synthetic */ PublishBBSController a;

        c(PublishBBSController r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(PublishBBSController r0, Bitmap r1) {
            b(r0, r1);
        }

        private static final void b(PublishBBSController r3, Bitmap r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            com.yy.base.logger.m.l("PublishBBSController", "handleLocalVideoSelectedBack", new Object[0]);
            PublishBBSController.access$saveBitmapFile(r3, r4);
            PublishBBSController.access$preUploadVideo(r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable final Bitmap r3) {
            if (r3 == null) goto L8;
            PublishWindow r0 = PublishBBSController.access$getMWindow$p(this.a);
            if (r0 == null) goto L6;
            r0.Ve(r3);
        L6:
            final PublishBBSController r1 = this.a;
            com.yy.base.taskexecutor.u.q(new e0(r1, r3));
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ PublishBBSController a;

        d(PublishBBSController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            PublishBBSController.access$updateLocationClose(this.a);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            PublishBBSController.access$getLocationInfo(this.a);
        }
    }

    public static final class e implements com.yy.hiyo.bbs.bussiness.publish.preview.a {
        final /* synthetic */ PublishBBSController a;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.publish.photo.c b;

        e(PublishBBSController r1, com.yy.hiyo.bbs.bussiness.publish.photo.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.bussiness.publish.preview.a
        public void a() {
            if (this.b.a() == false) goto L6;
            this.a.deletePhoto(this.b);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.publish.preview.a
        public void b() {
            if (PublishBBSController.access$getMPhotoPreviewWindow$p(this.a) == null) goto L9;
            PublishBBSController.access$getMChannelIdList$p(this.a).clear();
            com.yy.framework.core.ui.f r0 = PublishBBSController.m716access$getMWindowMgr$p$s1443034240(this.a);
            if (r0 == null) goto L7;
            r0.p(true, PublishBBSController.access$getMPhotoPreviewWindow$p(this.a));
        L7:
            PublishBBSController.access$setMPhotoPreviewWindow$p(this.a, null);
            return;
        }
    }

    public static final class f implements com.yy.hiyo.bbs.base.callback.e {
        f() {
        }

        @Override // com.yy.hiyo.bbs.base.callback.e
        public void a(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.bbs.base.callback.e
        public void b(@NotNull com.yy.hiyo.bbs.base.bean.n0 r8) {
            Intrinsics.checkNotNullParameter(r8, "permission");
            String r0 = "key_unlock_post" + com.yy.appbase.account.b.n();
            int r2 = com.yy.base.utils.d1.l(r0, 0);
            com.yy.base.logger.m.l("PublishBBSController", "PostPermissionStatus %s", new Object[]{Integer.valueOf(r2)});
            if (r2 == 0) goto L10;
            if (r2 == 1) goto L7;
            return;
        L7:
            if (r8.d() != 1) goto L16;
            com.yy.base.logger.m.l("PublishBBSController", "key_unlock_post 2", new Object[0]);
            com.yy.base.utils.d1.w(r0, 2);
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.l0, com.yy.hiyo.bbs.bussiness.notice.msg.a.a.a()));
            return;
        L16:
            return;
        L10:
            if (r8.d() != 2) goto L13;
            com.yy.base.logger.m.l("PublishBBSController", "key_unlock_post 1", new Object[0]);
            com.yy.base.utils.d1.w(r0, 1);
            return;
        L13:
            if (r8.d() != 1) goto L19;
            com.yy.base.logger.m.l("PublishBBSController", "key_unlock_post 3", new Object[0]);
            com.yy.base.utils.d1.w(r0, 3);
            return;
        }
    }

    public static final class g implements com.yy.location.a {
        final /* synthetic */ PublishBBSController a;

        g(PublishBBSController r1) {
            this.a = r1;
        }

        @Override // com.yy.location.a
        public void onLocationChanged(@Nullable com.yy.location.e r1, boolean r2) {
            PublishBBSController.access$updateLocationInfo(this.a, r1);
            com.yy.location.d.i(this);
        }
    }

    public static final class h implements com.yy.framework.core.ui.dialog.frame.f {
        final /* synthetic */ PublishBBSController a;

        h(PublishBBSController r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(PublishBBSController r0, View r1) {
            b(r0, r1);
        }

        private static final void b(PublishBBSController r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            PublishBBSController.m715access$getMDialogLinkManager$p$s1443034240(r0).a();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return com.yy.framework.core.ui.dialog.frame.g.f0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(@Nullable Dialog r5) {
            if (r5 == null) goto L5;
            final PublishBBSController r0 = this.a;
            Context r2 = PublishBBSController.m714access$getMContext$p$s1443034240(r0);
            Intrinsics.checkNotNullExpressionValue(r2, "mContext");
            com.yy.hiyo.bbs.bussiness.publish.dialog.a r1 = new com.yy.hiyo.bbs.bussiness.publish.dialog.a(r2);
            r1.setOkListener(new f0(r0));
            r5.setCancelable(true);
            r5.setCanceledOnTouchOutside(false);
            r5.setContentView(r1);
            return;
        }
    }

    @SourceDebugExtension
    public static final class i implements com.yy.hiyo.camera.base.ablum_select.listener.a {
        final /* synthetic */ PublishBBSController a;
        final /* synthetic */ AlbumConfig b;

        i(PublishBBSController r1, AlbumConfig r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(PublishBBSController r0, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
            b(r0, r1);
        }

        private static final void b(PublishBBSController r1, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$msg");
            PublishBBSController.access$handleVideoRecordInfoBack(r1, r2);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void E7(@NotNull final com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            final PublishBBSController r0 = this.a;
            com.yy.base.taskexecutor.u.W(new g0(r0, r3));
            PublishBBSController.access$setMProduceMode$p(this.a, EProduceMode.EProduceModeSelfie.ordinal());
            PublishBBSController.access$openWindowIfNeed(this.a, this.b);
            Bundle r4 = r3.b();
            if (r4 == null) goto L6;
            PostPublishUtil.saveUseVideoStickerId(r4.getInt("MASKID", -1));
            return;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void V5() {
            PublishBBSController.access$clearCallbackIfNeed(this.a);
            PublishBBSController.access$closeWindowIfOnlyVideo(this.a);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
            com.yy.hiyo.camera.base.ablum_select.listener.a.C1193a.a(this, r1);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void d8(int r4) {
            com.yy.base.logger.m.l("PublishBBSController", "onGallarySelect:" + r4, new Object[0]);
            PublishBBSController.access$setMProduceMode$p(this.a, EProduceMode.EProduceModeUpload.ordinal());
            if (r4 <= 0) goto L6;
            PublishBBSController.access$openWindowIfNeed(this.a, this.b);
            return;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void i9(@NotNull List<com.yy.base.image.compress.a> r7) {
            Intrinsics.checkNotNullParameter(r7, "infos");
            com.yy.base.logger.m.l("PublishBBSController", "openHagoAlbum onPatchInfoBack:" + Integer.valueOf(r7.size()), new Object[0]);
            ArrayList r0 = new ArrayList();
            PublishBBSController.access$getMPhotoInfos$p(this.a).addAll(r7);
            Iterator<T> r8 = r7.iterator();
        L3:
            boolean r3 = true;
            if (r8.hasNext() == false) goto L15;
            com.yy.base.image.compress.a r2 = (com.yy.base.image.compress.a) r8.next();
            String r4 = r2.f;
            if (r4 == null) goto L13;
            Intrinsics.checkNotNullExpressionValue(r4, "it.compressPath");
            if (r4.length() > 0) goto L11;
            r3 = false;
        L11:
            if (r3 == false) goto L13;
            String r5 = r2.b;
            Intrinsics.checkNotNullExpressionValue(r5, "it.path");
            r0.add(r5);
        L13:
            PostPublishUtil.saveUsePhotoStickerId(r2.j, r2.b);
            goto L3
        L15:
            if (r0.size() == 1) goto L17;
            PublishBBSController.access$compoundPhotoInfos(this.a);
            if ((!r0.isEmpty()) == true) goto L19;
        L24:
            PublishBBSController.access$setMProduceMode$p(this.a, EProduceMode.EProduceModeUpload.ordinal());
            PublishBBSController.access$openWindowIfNeed(this.a, this.b);
            return;
        L19:
            PublishBBSController.updatePhotoList$default(this.a, r0, null, 2, null);
            goto L24
        L17:
            if (x1.A((String) r0.get(0)) == false) goto L20;
            PublishBBSController.access$compoundPhotoInfos(this.a);
            goto L19
        L20:
            PublishBBSController.access$getMPhotoInfos$p(this.a).clear();
            PublishBBSController.access$handleLocalVideoSelectedBack(this.a, (String) r0.get(0));
            goto L24
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public void onBackPress() {
            com.yy.base.logger.m.l("PublishBBSController", "onBackPress====", new Object[0]);
            PublishBBSController.access$clearCallbackIfNeed(this.a);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void p4(@NotNull List<String> r5) {
            Intrinsics.checkNotNullParameter(r5, "paths");
            com.yy.base.logger.m.l("PublishBBSController", "openHagoAlbum back path:" + r5, new Object[0]);
            if (r5.size() == 1) goto L5;
            return;
        L5:
            if (w1.l0(r5.get(0)) == true) goto L9;
            com.yy.base.logger.m.w("PublishBBSController", "only one File is not exist", new Object[0]);
            return;
        L9:
            if (x1.A(r5.get(0)) == true) goto L13;
            PublishBBSController.access$handleLocalVideoSelectedBack(this.a, r5.get(0));
            return;
        }
    }

    @SourceDebugExtension
    public static final class j implements com.yy.appbase.common.e<com.yy.hiyo.bbs.bussiness.publish.preset.d> {
        final /* synthetic */ PublishBBSController a;

        j(PublishBBSController r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.bbs.bussiness.publish.preset.d r7) {
            if (r7 != null) goto L4;
            PublishWindow r8 = PublishBBSController.access$getMWindow$p(this.a);
            if (r8 == null) goto L28;
        L24:
            r8.Dd();
            return;
        L28:
            return;
        L4:
            if (r7.c() == null) goto L7;
            PublishBBSController r0 = this.a;
            com.yy.base.image.compress.a r1 = r7.c();
            Intrinsics.e(r1);
            String r2 = r1.b;
            Intrinsics.checkNotNullExpressionValue(r2, "data.videoInfo!!.path");
            PublishBBSController.access$setMVideoPath$p(r0, r2);
            PublishBBSController r3 = this.a;
            com.yy.base.image.compress.a r4 = r7.c();
            Intrinsics.e(r4);
            PublishBBSController.access$setMVideoWidth$p(r3, r4.c);
            PublishBBSController r5 = this.a;
            com.yy.base.image.compress.a r6 = r7.c();
            Intrinsics.e(r6);
            PublishBBSController.access$setMVideoHeight$p(r5, r6.d);
            PublishBBSController r9 = this.a;
            com.yy.base.image.compress.a r10 = r7.c();
            Intrinsics.e(r10);
            PublishBBSController.access$setMVideoDuration$p(r9, r10.e);
            PublishBBSController r11 = this.a;
            PublishBBSController.access$handleLocalVideoSelectedBack(r11, PublishBBSController.access$getMVideoPath$p(r11));
        L14:
            if (r7.b() == null) goto L19;
            PublishWindow r12 = PublishBBSController.access$getMWindow$p(this.a);
            if (r12 == null) goto L18;
            r12.ze(r7.b());
        L18:
            this.a.onContentChange();
        L19:
            r8 = PublishBBSController.access$getMWindow$p(this.a);
            if (r8 != null) goto L24;
            return;
        L7:
            if (r7.a() == null) goto L14;
            com.yy.base.logger.m.l("PublishBBSController", "precallback imageSize " + r7.a(), new Object[0]);
            ArrayList r13 = new ArrayList();
            ArrayList r14 = new ArrayList();
            List r15 = PublishBBSController.access$getMPhotoInfos$p(this.a);
            List<com.yy.base.image.compress.a> r16 = r7.a();
            Intrinsics.e(r16);
            r15.addAll(r16);
            List<com.yy.base.image.compress.a> r17 = r7.a();
            Intrinsics.e(r17);
            Iterator<T> r18 = r17.iterator();
        L10:
            if (r18.hasNext() == false) goto L12;
            com.yy.base.image.compress.a r19 = (com.yy.base.image.compress.a) r18.next();
            String r20 = r19.b;
            Intrinsics.checkNotNullExpressionValue(r20, "it.path");
            r13.add(r20);
            r14.add(Boolean.valueOf(r19.i));
            goto L10
        L12:
            PublishBBSController.access$updatePhotoList(this.a, r13, r14);
            goto L14
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(com.yy.hiyo.bbs.bussiness.publish.preset.d r1) {
            a(r1);
        }
    }

    public static final class k implements com.yy.hiyo.bbs.base.callback.c {
        final /* synthetic */ PublishBBSController a;

        k(PublishBBSController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.c
        public void onError() {
        }

        @Override // com.yy.hiyo.bbs.base.callback.c
        public void onSuccess(@NotNull List<TagBean> r2) {
            Intrinsics.checkNotNullParameter(r2, "tagBeanList");
            if ((!r2.isEmpty()) == false) goto L8;
            PublishBBSController r0 = this.a;
            PublishBBSController.access$setMHotTagList$p(r0, PublishBBSController.access$composeMoreTagList(r0, kotlin.collections.r.X0(r2)));
            PublishBBSController r3 = this.a;
            PublishBBSController.access$setMTagList$p(r3, PublishBBSController.access$getMHotTagList$p(r3));
            PublishWindow r4 = PublishBBSController.access$getMWindow$p(this.a);
            if (r4 == null) goto L9;
            r4.Le(PublishBBSController.access$getMTagList$p(this.a));
            return;
        L9:
            return;
        }
    }

    public static final class l implements com.yy.appbase.callback.b<List<? extends TagBean>> {
        final /* synthetic */ PublishBBSController a;

        l(PublishBBSController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends TagBean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("PublishBBSController", "requestKeywordTagList onFail", new Object[0]);
            if (Intrinsics.c(r4[1], PublishBBSController.access$getMRequestingKeywordTag$p(this.a)) == false) goto L6;
            PublishBBSController.access$setMRequestingKeywordTag$p(this.a, "");
            return;
        }

        public void a(@Nullable List<TagBean> r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.base.logger.m.l("PublishBBSController", "requestKeywordTagList onSuccess", new Object[0]);
            boolean r1 = true;
            if (Intrinsics.c(r6[1], PublishBBSController.access$getMRequestingKeywordTag$p(this.a)) == true) goto L6;
            com.yy.base.logger.m.l("PublishBBSController", "requestKeywordTagList callback keyword is not equal " + PublishBBSController.access$getMRequestingKeywordTag$p(this.a), new Object[0]);
            return;
        L6:
            if (r5 != null) goto L8;
        L11:
            if (r1 == false) goto L16;
            com.yy.base.logger.m.l("PublishBBSController", "requestKeywordTagList is null or empty", new Object[0]);
            PublishBBSController r7 = this.a;
            PublishBBSController.access$setMTagList$p(r7, PublishBBSController.access$getMHotTagList$p(r7));
            PublishWindow r8 = PublishBBSController.access$getMWindow$p(this.a);
            if (r8 == null) goto L20;
            r8.hf(PublishBBSController.access$getMTagList$p(this.a));
            return;
        L20:
            return;
        L16:
            PublishBBSController r9 = this.a;
            PublishBBSController.access$setMTagList$p(r9, PublishBBSController.access$composeMoreTagList(r9, kotlin.collections.r.X0(r5)));
            PublishWindow r10 = PublishBBSController.access$getMWindow$p(this.a);
            if (r10 == null) goto L21;
            r10.hf(PublishBBSController.access$getMTagList$p(this.a));
            return;
        L21:
            return;
        L8:
            if (r5.isEmpty() == true) goto L11;
            r1 = false;
            goto L11
        }
    }

    public PublishBBSController(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        this.mPhotoList = new ArrayList();
        this.mAudioPath = "";
        this.mVideoPath = "";
        this.mCoverPath = "";
        this.mSongIdMtv = "";
        this.mSongName = "";
        this.mVideoFrom = -1;
        this.mCityName = "";
        this.mPhotoEntityList = new ArrayList();
        this.mPhotoInfos = new ArrayList();
        this.mPhotoSizeInfos = new ArrayList();
        this.mContentTypes = new LinkedHashSet();
        this.mActivityId = "";
        this.tipsImgVideoEmpty = com.yy.base.utils.x0.k(R.string.short_tips_bbs_publish_unavailable);
        this.mLocalMtvTagId = "-100";
        this.mChannelIdList = new ArrayList();
        this.mAtNick = "";
        this.mAtUserList = new ArrayList();
        this.mAtType = 1;
        this.mServiceAtType = 1;
        this.mAtFrom = 1;
        this.jumpToolPageTab = -1;
        this.mHotTagList = new ArrayList();
        this.mTagList = new ArrayList();
        this.mListener = new g(this);
        this.mConfigCallback = new r(this);
        this.mPostPermissionDialog = new h(this);
        this.mEnableChangeTag = true;
        this.mPublishSyncMethod = 1;
        this.mRequestingKeywordTag = "";
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
        this.mIGetPermissionCallback = new f();
    }

    public static /* synthetic */ void AO(PublishBBSController r0) {
        abandonPreUploadVideoAndDeleteDraft$lambda$18(r0);
    }

    public static /* synthetic */ void BO(PublishBBSController r0, com.yy.location.e r1) {
        updateLocationInfo$lambda$41$lambda$40(r0, r1);
    }

    public static /* synthetic */ void CO(PublishBBSController r0, com.yy.appbase.common.c r1) {
        saveDraft$lambda$24(r0, r1);
    }

    public static /* synthetic */ void DO(PublishBBSController r0) {
        handleMessage$lambda$1(r0);
    }

    public static /* synthetic */ void EO(com.yy.appbase.callback.b r0, com.yy.hiyo.bbs.base.bean.b r1) {
        getValidActivityTagGuide$lambda$56(r0, r1);
    }

    public static /* synthetic */ void FO(String r0, PublishBBSController r1) {
        fixVideoInfo$lambda$15(r0, r1);
    }

    public static /* synthetic */ void GO(PublishBBSController r0) {
        init$lambda$11(r0);
    }

    public static /* synthetic */ void HO(PublishBBSController r0) {
        deleteDraft$lambda$26(r0);
    }

    public static /* synthetic */ void IO(String r0) {
        checkNeedDeleteFile$lambda$47(r0);
    }

    public static /* synthetic */ void JO(PublishBBSController r0) {
        openWindowIfNeed$lambda$9(r0);
    }

    public static /* synthetic */ void KO(PublishBBSController r0, IPInfo r1) {
        updateLocationInfoFromIp$lambda$43$lambda$42(r0, r1);
    }

    public static /* synthetic */ void LO(PublishBBSController r0, com.yy.hiyo.bbs.base.service.g r1) {
        notify$lambda$54$lambda$53(r0, r1);
    }

    public static /* synthetic */ void MO(PublishBBSController r0) {
        getLocationInfo$lambda$39(r0);
    }

    public static /* synthetic */ void NO(List r0) {
        fixPhotoInfo$lambda$17(r0);
    }

    public static /* synthetic */ void OO(PublishBBSController r0) {
        notify$lambda$55(r0);
    }

    public static /* synthetic */ void PO(PublishBBSController r0) {
        notify$lambda$54(r0);
    }

    private final void abandonPreUploadVideoAndDeleteDraft() {
        com.yy.base.taskexecutor.u.t(new t(this), new u(this));
    }

    private static final void abandonPreUploadVideoAndDeleteDraft$lambda$18(PublishBBSController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r0 = r2.mVideoPath;
        String r3 = r2.mCoverPath;
        com.yy.hiyo.bbs.bussiness.publish.g r1 = com.yy.hiyo.bbs.bussiness.publish.g.a;
        r1.e(r0);
        r1.g(r3);
    }

    private static final void abandonPreUploadVideoAndDeleteDraft$lambda$19(PublishBBSController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.deleteDraft();
        PostPublishUtil.clearUseStickerId();
    }

    public static final /* synthetic */ void access$abandonPreUploadVideoAndDeleteDraft(PublishBBSController r0) {
        r0.abandonPreUploadVideoAndDeleteDraft();
    }

    public static final /* synthetic */ void access$clearAtInfo(PublishBBSController r0) {
        r0.clearAtInfo();
    }

    public static final /* synthetic */ void access$clearCallbackIfNeed(PublishBBSController r0) {
        r0.clearCallbackIfNeed();
    }

    public static final /* synthetic */ void access$closeWindowIfOnlyVideo(PublishBBSController r0) {
        r0.closeWindowIfOnlyVideo();
    }

    public static final /* synthetic */ List access$composeMoreTagList(PublishBBSController r0, List r1) {
        return r0.composeMoreTagList(r1);
    }

    public static final /* synthetic */ void access$compoundPhotoInfos(PublishBBSController r0) {
        r0.compoundPhotoInfos();
    }

    public static final /* synthetic */ void access$finishWindow(PublishBBSController r0) {
        r0.finishWindow();
    }

    public static final /* synthetic */ void access$getLocationInfo(PublishBBSController r0) {
        r0.getLocationInfo();
    }

    public static final /* synthetic */ ArrayList access$getMChannelIdList$p(PublishBBSController r0) {
        return r0.mChannelIdList;
    }

    /* JADX INFO: renamed from: access$getMContext$p$s-1443034240, reason: not valid java name */
    public static final /* synthetic */ Context m714access$getMContext$p$s1443034240(PublishBBSController r0) {
        return r0.mContext;
    }

    /* JADX INFO: renamed from: access$getMDialogLinkManager$p$s-1443034240, reason: not valid java name */
    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h m715access$getMDialogLinkManager$p$s1443034240(PublishBBSController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ int access$getMFromType$p(PublishBBSController r0) {
        return r0.mFromType;
    }

    public static final /* synthetic */ List access$getMHotTagList$p(PublishBBSController r0) {
        return r0.mHotTagList;
    }

    public static final /* synthetic */ Function1 access$getMMsgCallback$p(PublishBBSController r0) {
        return r0.mMsgCallback;
    }

    public static final /* synthetic */ List access$getMPhotoInfos$p(PublishBBSController r0) {
        return r0.mPhotoInfos;
    }

    public static final /* synthetic */ PhotoPreviewWindow access$getMPhotoPreviewWindow$p(PublishBBSController r0) {
        return r0.mPhotoPreviewWindow;
    }

    public static final /* synthetic */ String access$getMRequestingKeywordTag$p(PublishBBSController r0) {
        return r0.mRequestingKeywordTag;
    }

    public static final /* synthetic */ TagBean access$getMTagBean$p(PublishBBSController r0) {
        return r0.mTagBean;
    }

    public static final /* synthetic */ List access$getMTagList$p(PublishBBSController r0) {
        return r0.mTagList;
    }

    public static final /* synthetic */ String access$getMVideoPath$p(PublishBBSController r0) {
        return r0.mVideoPath;
    }

    public static final /* synthetic */ PublishWindow access$getMWindow$p(PublishBBSController r0) {
        return r0.mWindow;
    }

    /* JADX INFO: renamed from: access$getMWindowMgr$p$s-1443034240, reason: not valid java name */
    public static final /* synthetic */ com.yy.framework.core.ui.f m716access$getMWindowMgr$p$s1443034240(PublishBBSController r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ void access$handleLocalVideoSelectedBack(PublishBBSController r0, String r1) {
        r0.handleLocalVideoSelectedBack(r1);
    }

    public static final /* synthetic */ void access$handleVideoRecordInfoBack(PublishBBSController r0, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
        r0.handleVideoRecordInfoBack(r1);
    }

    public static final /* synthetic */ void access$openWindowIfNeed(PublishBBSController r0, AlbumConfig r1) {
        r0.openWindowIfNeed(r1);
    }

    public static final /* synthetic */ void access$preUploadVideo(PublishBBSController r0) {
        r0.preUploadVideo();
    }

    public static final /* synthetic */ void access$saveBitmapFile(PublishBBSController r0, Bitmap r1) {
        r0.saveBitmapFile(r1);
    }

    public static final /* synthetic */ void access$saveDraft(PublishBBSController r0, com.yy.appbase.common.c r1) {
        r0.saveDraft(r1);
    }

    public static final /* synthetic */ void access$setMEnableChangeTag$p(PublishBBSController r0, boolean r1) {
        r0.mEnableChangeTag = r1;
    }

    public static final /* synthetic */ void access$setMHotTagList$p(PublishBBSController r0, List r1) {
        r0.mHotTagList = r1;
    }

    public static final /* synthetic */ void access$setMPhotoPreviewWindow$p(PublishBBSController r0, PhotoPreviewWindow r1) {
        r0.mPhotoPreviewWindow = r1;
    }

    public static final /* synthetic */ void access$setMProduceMode$p(PublishBBSController r0, int r1) {
        r0.mProduceMode = r1;
    }

    public static final /* synthetic */ void access$setMRequestingKeywordTag$p(PublishBBSController r0, String r1) {
        r0.mRequestingKeywordTag = r1;
    }

    public static final /* synthetic */ void access$setMTagBean$p(PublishBBSController r0, TagBean r1) {
        r0.mTagBean = r1;
    }

    public static final /* synthetic */ void access$setMTagList$p(PublishBBSController r0, List r1) {
        r0.mTagList = r1;
    }

    public static final /* synthetic */ void access$setMVideoDuration$p(PublishBBSController r0, int r1) {
        r0.mVideoDuration = r1;
    }

    public static final /* synthetic */ void access$setMVideoHeight$p(PublishBBSController r0, int r1) {
        r0.mVideoHeight = r1;
    }

    public static final /* synthetic */ void access$setMVideoPath$p(PublishBBSController r0, String r1) {
        r0.mVideoPath = r1;
    }

    public static final /* synthetic */ void access$setMVideoWidth$p(PublishBBSController r0, int r1) {
        r0.mVideoWidth = r1;
    }

    public static final /* synthetic */ void access$updateLocationClose(PublishBBSController r0) {
        r0.updateLocationClose();
    }

    public static final /* synthetic */ void access$updateLocationInfo(PublishBBSController r0, com.yy.location.e r1) {
        r0.updateLocationInfo(r1);
    }

    public static final /* synthetic */ void access$updateLocationInfoFromIp(PublishBBSController r0, IPInfo r1) {
        r0.updateLocationInfoFromIp(r1);
    }

    public static final /* synthetic */ void access$updatePhotoList(PublishBBSController r0, List r1, List r2) {
        r0.updatePhotoList(r1, r2);
    }

    private final void adJustParamsByAb() {
        this.jumpToolPageTab = -1;
        boolean r0 = com.yy.hiyo.bbs.base.e.a().getBoolean("topicDraft", false);
        com.yy.base.logger.m.l("PublishBBSController", "checkJumpTabAb=== from=" + this.mFromType + "  draft =" + r0 + ' ', new Object[0]);
        if (r0 == false) goto L5;
        return;
    L5:
        int r1 = this.mFromType;
        if (r1 != 2) goto L8;
    L9:
        LinkedHashMap r2 = new LinkedHashMap();
        r2.put("FocusTab", "video");
        this.mExtraPublishToolArguments = r2;
        return;
    L8:
        if (r1 == 8) goto L9;
    }

    private final void addAtUserInfo() {
        com.yy.hiyo.bbs.base.bean.a r0 = new com.yy.hiyo.bbs.base.bean.a();
        r0.e(this.mAtNick);
        r0.f(this.mAtUid);
        PublishWindow r1 = this.mWindow;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.xd(this.mAtUid, this.mAtNick, this.mAtFrom));
    L6:
        r0.d(r2);
        com.yy.base.logger.m.l("PublishBBSController", "addAtUserInfo, nick:%s, uid:%s", new Object[]{this.mAtNick, Long.valueOf(this.mAtUid)});
        if (this.mAtUserList.contains(r0) == true) goto L10;
        this.mAtUserList.add(r0);
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final boolean canImgOrVideoEmpty() {
        if (isAllTypesValid() == true) goto L10;
        Set r0 = kotlin.collections.r.Y0(this.mContentTypes);
        r0.remove(PostDefine$PublishType.IMG);
        r0.remove(PostDefine$PublishType.VIDEO);
        if (r0.isEmpty() == false) goto L11;
        return false;
    L11:
        return true;
    L10:
        return true;
    }

    private final void checkNeedDeleteFile(final String r4) {
        com.yy.base.logger.m.l("PublishBBSController", "delete addPhoto File", new Object[0]);
        com.yy.base.taskexecutor.u.q(new d0(r4));
    }

    private static final void checkNeedDeleteFile$lambda$47(String r1) {
        if (com.yy.hiyo.videorecord.v.a.a(r1) == false) goto L6;
        w1.B(new File(r1));
        return;
    }

    private final void checkPublishToolPage() {
        Map<String, ? extends Object> r0 = this.mExtraPublishToolArguments;
        if (r0 == null) goto L5;
        int r1 = r0.size();
    L6:
        if (r1 <= 0) goto L21;
        Map<String, ? extends Object> r2 = this.mExtraPublishToolArguments;
        Intrinsics.e(r2);
        Object r3 = r2.get("tagId");
        if ((r3 instanceof String) == false) goto L10;
        String r4 = (String) r3;
    L11:
        if (r4 != null) goto L14;
        r4 = "";
    L14:
        if (this.mTagBean == null) goto L16;
        return;
    L16:
        if (com.yy.base.utils.r.e(r4) == true) goto L23;
        com.yy.hiyo.bbs.base.service.j r5 = (com.yy.hiyo.bbs.base.service.j) getServiceManager().U(com.yy.hiyo.bbs.base.service.j.class);
        if (r5 == null) goto L24;
        r5.tD(r4, new a(this, r4));
        return;
    L24:
        return;
    L23:
        return;
    L10:
        r4 = null;
        goto L11
    L21:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private final void checkUpdateFinalTag() {
        if (this.mTagBean == null) goto L22;
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L7;
        String r1 = r0.getTopicContent();
    L8:
        boolean r2 = false;
        if (r1 == null) goto L19;
        TagBean r3 = this.mTagBean;
        if (r3 == null) goto L13;
        String r4 = r3.getMText();
    L14:
        if (r4 != null) goto L17;
        r4 = "";
    L17:
        if (kotlin.text.h.U(r1, r4, false, 2, null) == true) goto L19;
        r2 = true;
        goto L19
    L13:
        r4 = null;
    L19:
        if (r2 == false) goto L23;
        this.mTagBean = null;
        return;
    L23:
        return;
    L7:
        r1 = null;
        goto L8
    }

    private final void clearAtInfo() {
        this.mServiceAtType = 1;
        this.mAtType = 1;
        this.mAtNick = "";
        this.mAtUid = 0;
        this.mAtUserList.clear();
        this.mFromDraft = false;
    }

    private final void clearCallbackIfNeed() {
        if (this.mWindow != null) goto L6;
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).kw(null);
        return;
    }

    private final void closeWindowIfOnlyVideo() {
        PublishWindow r0 = this.mWindow;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mNeedPopWithoutVideo == true) goto L7;
        return;
    L7:
        if (r0.getPublishActivatedState() == true) goto L12;
        finishWindow(false);
        return;
    }

    private final List<Object> composeMoreTagList(List<Object> r5) {
        String r1 = com.yy.base.utils.x0.k(R.string.title_more_hot_topic);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_more_hot_topic)");
        String r2 = com.yy.base.utils.x0.k(R.string.subtitle_more_hot_topic_new);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.subtitle_more_hot_topic_new)");
        r5.add(0, new com.yy.hiyo.bbs.bussiness.publish.data.b(r1, r2));
        return r5;
    }

    private final void compoundPhotoInfos() {
        StringBuilder r0 = new StringBuilder();
        r0.append("compoundPhotoInfos begin ");
        r0.append(this.mPhotoSizeInfos);
        r0.append(' ');
        List<com.yy.base.image.compress.a> r1 = this.mPhotoInfos;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.size());
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("PublishBBSController", r0.toString(), new Object[0]);
        Iterator<com.yy.base.image.compress.a> r3 = this.mPhotoInfos.iterator();
    L8:
        if (r3.hasNext() == false) goto L15;
        com.yy.base.image.compress.a r4 = r3.next();
        Iterator<com.yy.base.image.compress.a> r5 = this.mPhotoSizeInfos.iterator();
    L11:
        if (r5.hasNext() == false) goto L8;
        com.yy.base.image.compress.a r6 = r5.next();
        if (Intrinsics.c(r6.b, r4.b) == false) goto L11;
        r4.c = r6.c;
        r4.d = r6.d;
        goto L11
    L15:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final boolean contentIsReallyNOEmpty() {
        PublishWindow r0 = this.mWindow;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getTopicContent().length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L18;
        String r1 = kotlin.text.h.f1(r0.getTopicContent()).toString();
        StringBuilder r3 = new StringBuilder();
        r3.append('#');
        TagBean r4 = this.mTagBean;
        if (r4 == null) goto L12;
        String r5 = r4.getMText();
    L13:
        r3.append(r5);
        if (Intrinsics.c(r1, r3.toString()) == true) goto L19;
        return true;
    L19:
        return false;
    L12:
        r5 = null;
        goto L13
    L18:
        return false;
    L7:
        r2 = false;
        goto L8
    }

    private final void deleteDraft() {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.bbs.bussiness.publish.i(this));
    }

    private static final void deleteDraft$lambda$26(PublishBBSController r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.hiyo.bbs.base.e.a().getBoolean("topicDraft", false) == false) goto L5;
        ((com.yy.appbase.service.o) r4.getServiceManager().U(com.yy.appbase.service.o.class)).Pk(BBSDraftDBBean.class).w();
        SharedPreferences.Editor r0 = com.yy.hiyo.bbs.base.e.a().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("topicDraft", false);
        r0.apply();
    L5:
        r4.deleteImagePathFile();
    }

    private final void deleteImagePathFile() {
        Iterator<com.yy.base.image.compress.a> r0 = this.mPhotoSizeInfos.iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        com.yy.base.image.compress.a r1 = r0.next();
        if (com.yy.base.utils.p1.G(r1.b) == false) goto L4;
        String r2 = r1.b;
        Intrinsics.checkNotNullExpressionValue(r2, "sizeInfo.path");
        if (kotlin.text.h.U(r2, "com.live.party", false, 2, null) == false) goto L4;
        String r3 = r1.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sizeInfo.path");
        if (kotlin.text.h.U(r3, "tmp", false, 2, null) == true) goto L14;
        String r4 = r1.b;
        Intrinsics.checkNotNullExpressionValue(r4, "sizeInfo.path");
        if (kotlin.text.h.U(r4, "temp", false, 2, null) == false) goto L4;
    L14:
        if (x1.A(r1.b) == false) goto L4;
        w1.B(new File(r1.b));
        goto L4
    }

    private final void finishWindow() {
        finishWindow(true);
    }

    private final void finishWindow(boolean r3) {
        if (this.mWindow == null) goto L6;
        this.mChannelIdList.clear();
        this.mWindowMgr.p(r3, this.mWindow);
        return;
    }

    private final void fixAtListPosition() {
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L5;
        List<MentionEditText.a> r1 = r0.getEditAtList();
    L6:
        if (r1 != null) goto L8;
    L24:
        this.mAtUserList.clear();
        return;
    L8:
        if (r1.isEmpty() == true) goto L24;
        this.mAtUserList.clear();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L12:
        if (r3.hasNext() == false) goto L19;
        Object r4 = r3.next();
        if (((MentionEditText.a) r4).c() < 0) goto L16;
        boolean r5 = true;
    L17:
        if (r5 == false) goto L12;
        r2.add(r4);
        goto L12
    L16:
        r5 = false;
        goto L17
    L19:
        Iterator r6 = r2.iterator();
    L21:
        if (r6.hasNext() == false) goto L23;
        MentionEditText.a r7 = (MentionEditText.a) r6.next();
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r8 = this.mAtUserList;
        com.yy.hiyo.bbs.base.bean.a r9 = new com.yy.hiyo.bbs.base.bean.a();
        r9.e(r7.b());
        r9.d(Integer.valueOf(r7.c()));
        r9.f(r7.d());
        r8.add(r9);
        goto L21
    L23:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void fixPhotoInfo(final List<com.yy.base.image.compress.a> r2) {
        if ((!r2.isEmpty()) == false) goto L6;
        com.yy.base.taskexecutor.u.q(new p(r2));
        return;
    }

    private static final void fixPhotoInfo$lambda$17(List r3) {
        Intrinsics.checkNotNullParameter(r3, "$list");
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        com.yy.base.image.compress.a r0 = (com.yy.base.image.compress.a) r4.next();
        Rect r1 = x1.c(r0.b);
        if (r1.width() <= 0) goto L4;
        r0.c = r1.right;
        r0.d = r1.bottom;
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.c.d(r0.b) == false) goto L10;
        r0.c = r1.bottom;
        r0.d = r1.right;
    L10:
        com.yy.base.logger.m.l("PublishBBSController", "fixPhotoInfo width=" + r0.c + " height=" + r0.d, new Object[0]);
        goto L4
    }

    private final void fixVideoInfo(final String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.q(new c0(r2, this));
    }

    private static final void fixVideoInfo$lambda$15(String r7, PublishBBSController r8) {
        Intrinsics.checkNotNullParameter(r7, "$videoPath");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        com.yy.hiyo.videorecord.bean.c r9 = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).sv(r7);
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.j > 0) goto L7;
        return;
    L7:
        if (r9.k <= 0) goto L25;
        boolean r4 = true;
        if (Math.abs(r9.n) != 90.0d) goto L11;
        boolean r0 = true;
    L12:
        if (r0 == false) goto L14;
    L20:
        r8.mVideoWidth = r9.k;
        int r10 = r9.j;
    L21:
        r8.mVideoHeight = r10;
        return;
    L14:
        if (Math.abs(r9.n) == 270.0d) goto L17;
        r4 = false;
    L17:
        if (r4 == true) goto L20;
        r8.mVideoWidth = r9.j;
        r10 = r9.k;
        goto L21
    L11:
        r0 = false;
        goto L12
    }

    private final void forceDeleteDraft() {
        if (com.yy.hiyo.bbs.base.e.a().getBoolean("topicDraft", false) == false) goto L6;
        com.yy.base.logger.m.l("PublishBBSController", "delete forceDeleteDraft ========= ", new Object[0]);
        ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(BBSDraftDBBean.class).w();
        SharedPreferences.Editor r0 = com.yy.hiyo.bbs.base.e.a().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("topicDraft", false);
        r0.apply();
        return;
    }

    private final void getLocationFromIp() {
        IPInfo r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).m9();
        if (r1 == null) goto L5;
        updateLocationInfoFromIp(r1);
        return;
    L5:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Lk(new b(this));
    }

    private final void getLocationInfo() {
        this.mLocationShow = true;
        com.yy.base.taskexecutor.u.W(new w(this));
        com.yy.location.d.c(this.mListener);
        updateLocationInfo(com.yy.location.d.f(false));
        getLocationFromIp();
    }

    private static final void getLocationInfo$lambda$39(PublishBBSController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.mLocationShow == false) goto L8;
        PublishWindow r3 = r2.mWindow;
        if (r3 == null) goto L9;
        String r0 = com.yy.base.utils.x0.k(R.string.publish_location_requireing);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.publish_location_requireing)");
        r3.ef(r0, false);
        return;
    L9:
        return;
    }

    private final String getSnapshotPhotoPath() {
        long r0 = System.currentTimeMillis();
        StringBuilder r2 = new StringBuilder();
        r2.append(this.mContext.getCacheDir().getAbsolutePath());
        String r3 = File.separator;
        r2.append(r3);
        r2.append("bbs");
        r2.append(r3);
        r2.append("image");
        r2.append(r3);
        r2.append(r0);
        r2.append(".jpg");
        String r1 = r2.toString();
        if (new File(r1).exists() == true) goto L5;
        w1.y(r1);
    L5:
        return r1;
    }

    private static final void getValidActivityTagGuide$lambda$56(com.yy.appbase.callback.b r9, com.yy.hiyo.bbs.base.bean.b r10) {
        Intrinsics.checkNotNullParameter(r9, "$callback");
        if (r10 == null) goto L5;
        com.yy.hiyo.bbs.base.bean.v0 r11 = r10.t();
    L6:
        com.yy.base.logger.m.l("PublishBBSController", "getValidActivityTagGuide data:" + r11, new Object[0]);
        if (r11 == null) goto L20;
        SharedPreferences r0 = com.yy.hiyo.bbs.base.e.a();
        String r4 = r0.getString("bbs_activity_tag_guide_id", "");
        SharedPreferences.Editor r5 = r0.edit();
        if (Intrinsics.c(r4, r11.a()) == true) goto L11;
        com.yy.base.logger.m.l("PublishBBSController", "cacheGuideId:" + r4, new Object[0]);
        r5.putString("bbs_activity_tag_guide_id", r11.a());
        r5.putInt("bbs_activity_tag_guide_limit", 1);
        boolean r2 = true;
    L16:
        r5.apply();
        if (r2 == false) goto L19;
        r9.O1(r11, new Object[0]);
        return;
    L19:
        com.yy.base.logger.m.d("PublishBBSController", "condition not show", new Object[0]);
        r9.W8(1, "condition not show", new Object[0]);
        return;
    L11:
        int r1 = r0.getInt("bbs_activity_tag_guide_limit", 0);
        if (r1 >= r11.d()) goto L14;
        r5.putInt("bbs_activity_tag_guide_limit", r1 + 1);
        r2 = true;
    L15:
        com.yy.base.logger.m.l("PublishBBSController", "hasShowTime:" + r1 + ", limit:" + r11.d(), new Object[0]);
        goto L16
    L14:
        r2 = false;
        goto L15
    L20:
        com.yy.base.logger.m.d("PublishBBSController", "tag conf null", new Object[0]);
        r9.W8(2, "tag conf null", new Object[0]);
        return;
    L5:
        r11 = null;
        goto L6
    }

    private final com.yy.hiyo.bbs.bussiness.publish.data.e getVideoInfo() {
        if (this.mVideoPath.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L10;
        return null;
    L10:
        return new com.yy.hiyo.bbs.bussiness.publish.data.e(this.mVideoPath, this.mVideoDuration, this.mCoverPath, 1, this.mVideoWidth, this.mVideoHeight, "", "", "", "", this.mSongIdMtv, this.mSongName, this.mVideoFrom, this.mVideoBitrate, this.mVideoCodec);
    L5:
        r1 = false;
        goto L6
    }

    private final void goPublishToolPage(com.yy.appbase.permission.i r7) {
        Map<String, ? extends Object> r0 = this.mExtraPublishToolArguments;
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r0.get("PopWithoutVideo");
        if (r1 != null) goto L8;
    L10:
        Object r2 = r0.get("FocusTab");
        int r3 = 4;
        if ((r2 instanceof String) == false) goto L21;
        String r4 = (String) r2;
        if (kotlin.text.h.z("photo", r4, true) == false) goto L16;
        r3 = 1;
        goto L21
    L16:
        if (kotlin.text.h.z("video", r4, true) == false) goto L19;
        r3 = 2;
        goto L21
    L19:
        if (kotlin.text.h.z("mtv", r4, true) == false) goto L21;
        r3 = 8;
    L21:
        AlbumConfig r5 = new AlbumConfig();
        r5.maxCount = 9;
        r5.type = 6;
        r5.styleType = 2;
        r5.mFocusMediaTab = r3;
        r5.mMediaMode = 0;
        r5.isDirToolPage = true;
        r5.toolMap.putAll(r0);
        this.jumpToolPageTab = r3;
        openHagoAlbum(r5, r7);
        checkPublishToolPage();
        this.mExtraPublishToolArguments = null;
        return;
    L8:
        if (Intrinsics.c(r1, "1") == false) goto L10;
        this.mNeedPopWithoutVideo = true;
        goto L10
    }

    private final void handleLocalVideoSelectedBack(String r4) {
        this.mVideoPath = r4;
        com.yy.base.logger.m.d("PublishBBSController", "select video callback info handleLocalVideoSelectedBack", new Object[0]);
        if (this.mWindow != null) goto L5;
        return;
    L5:
        com.yy.base.imageloader.g.H(this.mContext, r4, new c(this));
    }

    private static final void handleLocation$lambda$37(PublishBBSController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.appbase.permission.helper.e.v(r2.getActivity()) == false) goto L5;
        r2.getLocationInfo();
        return;
    L5:
        com.yy.appbase.permission.helper.e.H(r2.getActivity(), new d(r2), true);
    }

    private static final void handleMessage$lambda$1(PublishBBSController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.closeWindowIfOnlyVideo();
    }

    private final void handleOpenPublishWindow(Message r11) {
        ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).o4();
        if (this.mPublishing == false) goto L7;
        com.yy.base.logger.m.l("PublishBBSController", "return 1", new Object[0]);
        ToastUtils.l(this.mContext, R.string.tips_post_publish_status_sending);
        return;
    L7:
        if (com.yy.appbase.account.b.r() == false) goto L10;
        com.yy.base.logger.m.l("PublishBBSController", "return 2", new Object[0]);
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.MSG_BASE_LOGIN_OPEN_WINDOW);
        return;
    L10:
        boolean r1 = true;
        this.mEnableChangeTag = true;
        if (r11.getData() == null) goto L20;
        if (r11.getData().containsKey(RemoteMessageConst.Notification.CHANNEL_ID) == false) goto L20;
        String r4 = r11.getData().getString(RemoteMessageConst.Notification.CHANNEL_ID);
        ArrayList<String> r5 = this.mChannelIdList;
        if (r5 == null) goto L20;
        r5.clear();
        if (r4 == null) goto L20;
        this.mChannelIdList.add(r4);
    L20:
        if (r11.getData() != null) goto L22;
    L24:
        Bundle r6 = r11.getData();
        Set<String> r7 = null;
        if (r6 == null) goto L27;
        Boolean r8 = Boolean.valueOf(r6.containsKey("click_from"));
    L29:
        if (com.yy.appbase.extension.a.a(r8) == false) goto L31;
        int r9 = r11.getData().getInt("click_from", -1);
    L32:
        int r10 = ((com.yy.hiyo.bbs.base.service.g) getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class)).aA();
        if (r10 == 1) goto L46;
        int r12 = r11.arg1;
        if (r12 == 7) goto L46;
        if (r12 == 31) goto L46;
        com.yy.base.logger.m.l("PublishBBSController", "return permission:" + r10, new Object[0]);
        if (r10 != 3) goto L42;
    L44:
        ToastUtils.l(this.mContext, R.string.title_can_not_create_post);
    L45:
        com.yy.base.logger.m.l("PublishBBSController", "getPostPermissionCache: " + ((com.yy.hiyo.bbs.base.service.g) getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class)).aA(), new Object[0]);
        return;
    L42:
        if (r10 == 4) goto L44;
        this.mDialogLinkManager.x(this.mPostPermissionDialog);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "no_post_pop_show"));
    L46:
        Object r0 = r11.obj;
        if ((r0 instanceof TagBean) == false) goto L50;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.TagBean");
        this.mTagBean = (TagBean) r0;
    L106:
        if (r9 != (-1)) goto L108;
        com.yy.appbase.permission.i r2 = null;
    L109:
        TagBean r13 = this.mTagBean;
        if (r13 != null) goto L112;
    L119:
        this.mFromType = r11.arg1;
        com.yy.base.logger.m.l("PublishBBSController", "return showWindow mTagBean:" + this.mTagBean, new Object[0]);
        if (this.mFromType == 6) goto L123;
        r1 = false;
    L123:
        this.mHideSyncChannelIcon = r1;
        this.mPublishSyncMethod = 2;
        if (this.mIsDeeplinkToPublish == true) goto L126;
        adJustParamsByAb();
    L126:
        Map<String, ? extends Object> r14 = this.mExtraPublishToolArguments;
        if (r14 == null) goto L129;
        int r15 = r14.size();
    L130:
        if (r15 <= 0) goto L139;
        StringBuilder r16 = new StringBuilder();
        r16.append("publishToolpage size== ");
        Map<String, ? extends Object> r17 = this.mExtraPublishToolArguments;
        if (r17 == null) goto L134;
        Integer r18 = Integer.valueOf(r17.size());
    L135:
        r16.append(r18);
        com.yy.base.logger.m.l("PublishBBSController", r16.toString(), new Object[0]);
        StringBuilder r19 = new StringBuilder();
        r19.append("publishToolpage size== ");
        Map<String, ? extends Object> r3 = this.mExtraPublishToolArguments;
        if (r3 == null) goto L138;
        r7 = r3.keySet();
    L138:
        r19.append(r7);
        com.yy.base.logger.m.l("PublishBBSController", r19.toString(), new Object[0]);
        goPublishToolPage(r2);
    L141:
        if (com.yy.base.utils.r.e(this.mPreSetMediaInfo) == true) goto L145;
        procssPreMedia(this.mPreSetMediaInfo);
        return;
    L145:
        return;
    L134:
        r18 = null;
        goto L135
    L139:
        com.yy.base.logger.m.l("PublishBBSController", "open publishWindow", new Object[0]);
        showWindow();
        goto L141
    L129:
        r15 = 0;
        goto L130
    L112:
        if (r13.isAvailable() == true) goto L117;
        if (r13.isOperationalTag() == false) goto L117;
    L118:
        this.mTagBean = null;
        this.mEnableChangeTag = true;
    L117:
        if (com.yy.base.utils.r.e(r13.getMText()) == false) goto L119;
    L108:
        r2 = new com.yy.appbase.permission.i(r9);
        goto L109
    L50:
        if ((r0 instanceof Map) == false) goto L106;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        Map r20 = (Map) r0;
        Object r21 = r20.get(RemoteMessageConst.Notification.TAG);
        if ((r21 instanceof TagBean) == false) goto L54;
        TagBean r22 = (TagBean) r21;
    L55:
        this.mTagBean = r22;
        Object r23 = r20.get("callback");
        if (kotlin.jvm.internal.e0.m(r23, 1) == false) goto L58;
        Function1<? super com.yy.hiyo.bbs.h1, Unit> r24 = (Function1) r23;
    L59:
        this.mMsgCallback = r24;
        Object r25 = r20.get("activityId");
        if ((r25 instanceof String) == false) goto L62;
        String r26 = (String) r25;
    L63:
        String r27 = "";
        if (r26 != null) goto L66;
        r26 = "";
    L66:
        this.mActivityId = r26;
        Object r28 = r20.get("backSquare");
        if ((r28 instanceof Boolean) == false) goto L69;
        Boolean r29 = (Boolean) r28;
    L70:
        if (r29 == null) goto L72;
        boolean r30 = r29.booleanValue();
    L73:
        this.mBackSquare = r30;
        Object r31 = r20.get("deeplinkToPublish");
        if ((r31 instanceof Boolean) == false) goto L76;
        Boolean r32 = (Boolean) r31;
    L77:
        if (r32 == null) goto L79;
        boolean r33 = r32.booleanValue();
    L80:
        this.mIsDeeplinkToPublish = r33;
        Object r34 = r20.get("types");
        if ((r34 instanceof List) == false) goto L83;
        this.mContentTypes.clear();
        this.mContentTypes.addAll((List) r34);
    L83:
        Object r35 = r20.get("enableChangeTag");
        if ((r35 instanceof Boolean) == false) goto L86;
        Boolean r36 = (Boolean) r35;
    L87:
        if (r36 == null) goto L89;
        boolean r37 = r36.booleanValue();
    L90:
        this.mEnableChangeTag = r37;
        Object r38 = r20.get("ExtraPublishTool");
        if ((r38 instanceof Map) == false) goto L93;
        this.mExtraPublishToolArguments = (Map) r38;
    L94:
        Object r39 = r20.get(RemoteMessageConst.Notification.CONTENT);
        if ((r39 instanceof String) == false) goto L97;
        String r40 = (String) r39;
    L98:
        if (r40 == null) goto L101;
        r27 = r40;
    L101:
        this.mPreSetMediaInfo = r27;
        Object r41 = r20.get("roomPostBean");
        if ((r41 instanceof com.yy.hiyo.bbs.base.bean.r0) == false) goto L104;
        com.yy.hiyo.bbs.base.bean.r0 r42 = (com.yy.hiyo.bbs.base.bean.r0) r41;
    L105:
        this.mRoomPostBean = r42;
        goto L106
    L104:
        r42 = null;
        goto L105
    L97:
        r40 = null;
        goto L98
    L93:
        this.mExtraPublishToolArguments = null;
        goto L94
    L89:
        r37 = true;
        goto L90
    L86:
        r36 = null;
        goto L87
    L79:
        r33 = false;
        goto L80
    L76:
        r32 = null;
        goto L77
    L72:
        r30 = false;
        goto L73
    L69:
        r29 = null;
        goto L70
    L62:
        r26 = null;
        goto L63
    L58:
        r24 = null;
        goto L59
    L54:
        r22 = null;
        goto L55
    L31:
        r9 = -1;
        goto L32
    L27:
        r8 = null;
        goto L29
    L22:
        if (r11.getData().containsKey("userRole") == false) goto L24;
        this.mUserRole = r11.getData().getInt("userRole");
        goto L24
    }

    private final void handleVideoRecordInfoBack(com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r12) {
        com.yy.base.logger.m.l("PublishBBSController", "handleVideoRecordInfoBack msg:" + r12 + "  mTempVideoFile:" + this.mTempVideoFile + " pending:" + this.mTempVideoPendingPublish, new Object[0]);
        this.mVideoWidth = 576;
        this.mVideoHeight = Segment.SHARE_MINIMUM;
        this.mVideoBitrate = r12.g;
        this.mVideoCodec = r12.h;
        int r0 = r12.e;
        if (r0 == 0) goto L6;
        this.mVideoDuration = r0;
    L6:
        if (this.mTempVideoFile == true) goto L8;
    L16:
        this.mTempVideoFile = false;
        String r1 = r12.b;
        Intrinsics.checkNotNullExpressionValue(r1, "msg.path");
        this.mVideoPath = r1;
        String r2 = r12.a();
        if (r2 == null) goto L19;
        this.mCoverPath = r2;
    L19:
        PublishWindow r3 = this.mWindow;
        if (r3 == null) goto L23;
        r3.Xe(this.mCoverPath);
    L23:
        if (this.mTempVideoFile == true) goto L25;
        preUploadVideo();
    L25:
        Bundle r13 = r12.b();
        boolean r4 = true;
        if (r13 != null) goto L28;
    L30:
        boolean r8 = false;
    L32:
        if (r8 == false) goto L40;
        this.mSongIdMtv = String.valueOf(r13.getString("SONGID"));
        this.mSongName = String.valueOf(r13.getString("SONGNAME"));
        this.mVideoFrom = 8;
        if (this.mTagBean != null) goto L38;
        PublishWindow r5 = this.mWindow;
        if (r5 == null) goto L38;
        r5.zd();
    L38:
        com.yy.base.logger.m.l("PublishBBSController", "TAG===$ " + this.mTagBean, new Object[0]);
        com.yy.base.logger.m.l("PublishBBSController", "mtvSongid == " + this.mSongIdMtv, new Object[0]);
        com.yy.hiyo.bbs.b1.a.X();
    L40:
        if (r13 != null) goto L42;
    L44:
        r4 = false;
    L45:
        if (r4 == false) goto L47;
        this.mSongIdMtv = String.valueOf(r13.getString("SONGID"));
        this.mSongName = String.valueOf(r13.getString("SONGNAME"));
        this.mVideoFrom = 4;
        com.yy.base.logger.m.l("PublishBBSController", "videoSongid == " + this.mSongIdMtv, new Object[0]);
    L47:
        com.yy.base.logger.m.l("PublishBBSController", "===== " + this.mTempVideoFile + ' ' + this.mVideoPath, new Object[0]);
        return;
    L42:
        if (r13.getLong("VIDEOFROM", 0) != 4) goto L44;
    L28:
        if (r13.getLong("VIDEOFROM", 0) != 8) goto L30;
        r8 = true;
        goto L32
    L8:
        if (this.mTempVideoPendingPublish == false) goto L16;
        this.mTempVideoFile = false;
        String r6 = r12.b;
        Intrinsics.checkNotNullExpressionValue(r6, "msg.path");
        this.mVideoPath = r6;
        String r14 = r12.a();
        if (r14 == null) goto L12;
        this.mCoverPath = r14;
    L12:
        PublishWindow r15 = this.mWindow;
        if (r15 == null) goto L15;
        r15.Dd();
    L15:
        publish(false);
    }

    private final void init() {
        boolean r0 = false;
        this.mPublishVisiblity = 0;
        TagBean r1 = this.mTagBean;
        if (r1 == null) goto L26;
        String r3 = null;
        if (r1 == null) goto L13;
        String r2 = r1.getMText();
        if (r2 == null) goto L13;
        if (r2.length() <= 0) goto L11;
        boolean r4 = true;
    L12:
        Boolean r5 = Boolean.valueOf(r4);
    L15:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L26;
        PublishWindow r6 = this.mWindow;
        if (r6 == null) goto L22;
        StringBuilder r7 = new StringBuilder();
        r7.append('#');
        TagBean r8 = this.mTagBean;
        if (r8 == null) goto L21;
        r3 = r8.getMText();
    L21:
        r7.append(r3);
        r6.setContentTopic(r7.toString());
    L22:
        PublishWindow r9 = this.mWindow;
        if (r9 == null) goto L26;
        r9.setHasDefaultTag(true);
        goto L26
    L11:
        r4 = false;
    L13:
        r5 = null;
    L26:
        if (this.mPhotoEntityList.size() >= 9) goto L28;
        this.mPhotoEntityList.add(new com.yy.hiyo.bbs.bussiness.publish.photo.a());
    L29:
        PublishWindow r10 = this.mWindow;
        if (r10 == null) goto L32;
        r10.ff(this.mPhotoEntityList);
    L32:
        PublishWindow r11 = this.mWindow;
        if (r11 == null) goto L36;
        r11.kf(this.mHideSyncChannelIcon, this.mPublishSyncMethod);
    L36:
        if (this.mFromDraft == false) goto L38;
    L50:
        com.yy.base.taskexecutor.u.q(new x(this));
        if (isAllTypesValid() == false) goto L53;
    L56:
        r0 = true;
    L57:
        PublishWindow r12 = this.mWindow;
        if (r12 == null) goto L60;
        r12.setHasAlbumEntry(r0);
    L60:
        PublishWindow r13 = this.mWindow;
        if (r13 == null) goto L64;
        r13.setEnableChangeTag(this.mEnableChangeTag);
    L64:
        if (this.mEnableChangeTag == false) goto L66;
        requestHotTagList();
    L66:
        PublishWindow r14 = this.mWindow;
        if (r14 == null) goto L70;
        r14.Pe(this.mRoomPostBean);
        return;
    L70:
        return;
    L53:
        if (this.mContentTypes.contains(PostDefine$PublishType.IMG) == true) goto L56;
        if (this.mContentTypes.contains(PostDefine$PublishType.VIDEO) == false) goto L57;
    L38:
        if (this.mAtNick.length() <= 0) goto L40;
        boolean r15 = true;
    L42:
        if (r15 == false) goto L47;
        if (this.mAtType == 2) goto L48;
    L49:
        addAtUserInfo();
    L48:
        String r16 = com.yy.base.utils.x0.k(R.string.title_mention_fans_tips);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.title_mention_fans_tips)");
        this.mAtNick = r16;
        goto L49
    L47:
        if (this.mAtType != 2) goto L50;
    L40:
        r15 = false;
        goto L42
    L28:
        com.yy.base.logger.m.l("PublishBBSController", "IS MAX IMAGEPAHT", new Object[0]);
        goto L29
    }

    private static final void init$lambda$11(PublishBBSController r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        boolean r0 = com.yy.appbase.permission.helper.e.v(r5.getActivity());
        r5.mLocationConfigClose = com.yy.hiyo.bbs.base.e.a().getBoolean("bbs_topic_location_close", false);
        com.yy.base.logger.m.l("PublishBBSController", "init mLocationConfigClose: " + r5.mLocationConfigClose + ", locationPermission: " + r0, new Object[0]);
        if (r5.mLocationConfigClose == true) goto L6;
        if (r0 == false) goto L6;
        r5.getLocationInfo();
    L7:
        boolean r1 = com.yy.hiyo.bbs.base.e.a().getBoolean("topicDraft", false);
        r5.mFromDraft = r1;
        if (r1 == false) goto L11;
        com.yy.base.logger.m.l("PublishBBSController", " need show draft", new Object[0]);
        r5.showDraft();
        return;
    L11:
        return;
    L6:
        r5.updateLocationClose();
        goto L7
    }

    private final void initWindowInfo() {
        if (com.yy.base.utils.r.e(this.mVideoPath) == false) goto L5;
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L28;
        r0.ff(this.mPhotoEntityList);
        return;
    L28:
        return;
    L5:
        if (com.yy.base.utils.r.e(this.mCoverPath) == false) goto L7;
        handleLocalVideoSelectedBack(this.mVideoPath);
    L11:
        if (com.yy.base.utils.r.e(this.mSongIdMtv) == false) goto L13;
        return;
    L13:
        if (this.mVideoFrom == 8) goto L15;
        return;
    L15:
        if (this.mTagBean != null) goto L25;
        PublishWindow r1 = this.mWindow;
        if (r1 == null) goto L26;
        r1.zd();
        return;
    L26:
        return;
    L25:
        return;
    L7:
        PublishWindow r2 = this.mWindow;
        if (r2 == null) goto L11;
        r2.Xe(this.mCoverPath);
        goto L11
    }

    private final boolean isAllTypesValid() {
        if (this.mContentTypes.isEmpty() == false) goto L5;
    L8:
        return true;
    L5:
        if (this.mContentTypes.contains(PostDefine$PublishType.ALL) == true) goto L8;
        return false;
    }

    private final boolean isTypeImage() {
        return !this.mPhotoList.isEmpty();
    }

    private final boolean isTypeText() {
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L13;
        String r1 = r0.getPublishTopicContent();
        if (r1 == null) goto L13;
        String r2 = kotlin.text.h.f1(r1).toString();
        if (r2 == null) goto L13;
        if (r2.length() <= 0) goto L11;
        boolean r3 = true;
    L12:
        Boolean r4 = Boolean.valueOf(r3);
    L15:
        return com.yy.appbase.extension.a.a(r4);
    L11:
        r3 = false;
    L13:
        r4 = null;
        goto L15
    }

    private final boolean isTypeVideo() {
        if (this.mVideoPath.length() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean isValidType(PostDefine$PublishType r3) {
        Set<PostDefine$PublishType> r0 = this.mContentTypes;
        if (isAllTypesValid() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.contains(r3) == true) goto L8;
        return false;
    }

    private static final void mConfigCallback$lambda$0(PublishBBSController r3, com.yy.hiyo.bbs.base.bean.b r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("PublishBBSController", "mConfigCallback :" + r4.l(), new Object[0]);
        PublishWindow r5 = r3.mWindow;
        if (r5 == null) goto L6;
        r5.cf(r4.l(), r4.m());
        return;
    }

    private static final void notify$lambda$54(final PublishBBSController r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.getServiceManager().d(com.yy.hiyo.bbs.base.service.g.class, new q(r3));
    }

    private static final void notify$lambda$54$lambda$53(PublishBBSController r1, com.yy.hiyo.bbs.base.service.g r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.JN(r1.mIGetPermissionCallback);
    }

    private static final void notify$lambda$55(PublishBBSController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.hiyo.bbs.base.service.g) r1.getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class)).JN(null);
    }

    private static final void onTagAdded$showTagWaringTextOneDayWithAb(PublishBBSController r7) {
        long r1 = com.yy.base.utils.d1.n("key_post_tag_waring_show_time", 0);
        long r3 = System.currentTimeMillis();
        if (com.yy.base.utils.s1.r(r1, r3) == false) goto L5;
        return;
    L5:
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.POST_TAG_WARING);
        if (r2 == null) goto L8;
        String r4 = r2.getStringValue("waring_text");
    L10:
        if (r4 != null) goto L12;
    L15:
        boolean r6 = true;
    L16:
        if (r6 == true) goto L21;
        PublishWindow r8 = r7.mWindow;
        if (r8 == null) goto L22;
        r8.Ue(r4);
        com.yy.base.utils.d1.x("key_post_tag_waring_show_time", r3);
        com.yy.base.utils.d1.w("key_post_tag_waring_show_times", com.yy.base.utils.d1.l("key_post_tag_waring_show_times", 0) + 1);
        return;
    L22:
        return;
    L21:
        return;
    L12:
        if (r4.length() == 0) goto L15;
        r6 = false;
        goto L16
    L8:
        r4 = null;
        goto L10
    }

    private final void openHagoAlbum(AlbumConfig r5, com.yy.appbase.permission.i r6) {
        registerMessage(com.yy.hiyo.camera.base.ablum_select.a.d);
        this.mCheckDouble = false;
        com.yy.hiyo.camera.base.a r0 = (com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class);
        com.yy.hiyo.camera.base.d r1 = new com.yy.hiyo.camera.base.d(7, 1.0f);
        r1.h(r6);
        r0.ga(r1, r5, new i(this, r5));
    }

    static /* synthetic */ void openHagoAlbum$default(PublishBBSController r0, AlbumConfig r1, com.yy.appbase.permission.i r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.openHagoAlbum(r1, r2);
    }

    private final void openTopicSource(FromType r9) {
        TagBean r0 = this.mTagBean;
        if (r0 == null) goto L5;
        String r2 = r0.getMTopicId();
    L6:
        TagBean r1 = this.mTagBean;
        if (r1 == null) goto L9;
        String r4 = r1.getMText();
    L10:
        com.yy.hiyo.bbs.base.bean.b1 r7 = new com.yy.hiyo.bbs.base.bean.b1(r9, r2, true, r4, "", new PublishBBSController$openTopicSource$param$1(this));
        if (r9 != FromType.ADD_TAG_GUIDE) goto L13;
        r7.h(new C40191(this));
    L13:
        Message r10 = Message.obtain();
        r10.what = com.yy.appbase.a.s.l;
        r10.obj = r7;
        sendMessage(r10);
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final void openWindowIfNeed(AlbumConfig r4) {
        if (r4.isDirToolPage == false) goto L14;
        Map<String, Object> r5 = r4.toolMap;
        Intrinsics.checkNotNullExpressionValue(r5, "albumConfig.toolMap");
        if ((!r5.isEmpty()) == false) goto L14;
        if (this.mWindow == null) goto L9;
        com.yy.base.logger.m.l("PublishBBSController", "openWindowIfNeed window isAdd", new Object[0]);
        return;
    L9:
        if (this.isPendLoadWindow == false) goto L12;
        com.yy.base.logger.m.l("PublishBBSController", "openWindowIfNeed window is pending new", new Object[0]);
        return;
    L12:
        this.isPendLoadWindow = true;
        com.yy.base.logger.m.l("PublishBBSController", "openWindowIfNeed newWindow", new Object[0]);
        forceDeleteDraft();
        com.yy.base.taskexecutor.u.W(new m(this));
        return;
    L14:
        com.yy.base.logger.m.l("PublishBBSController", "openWindowIfNeed noNeed openWindow", new Object[0]);
    }

    private static final void openWindowIfNeed$lambda$9(PublishBBSController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.showWindow();
        r1.isPendLoadWindow = false;
        r1.initWindowInfo();
    }

    private final void preUploadVideo() {
        com.yy.hiyo.bbs.bussiness.publish.g r0 = com.yy.hiyo.bbs.bussiness.publish.g.a;
        r0.i(this.mVideoPath);
        r0.k(this.mCoverPath);
    }

    private final void procssPreMedia(String r3) {
        if (com.yy.base.utils.r.e(r3) == false) goto L5;
        return;
    L5:
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L8;
        r0.Oe();
    L8:
        Intrinsics.e(r3);
        com.yy.base.taskexecutor.u.q(new BbsPresetTask(r3, new j(this)));
    }

    private final <T> boolean removeOnlyOne(Collection<T> r2, Function1<? super T, Boolean> r3) {
        Iterator<T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (r3.invoke(r4.next()).booleanValue() == false) goto L4;
        r4.remove();
        return true;
    L9:
        return false;
    }

    private final void removePhotoInfos(String r3) {
        Iterator<com.yy.base.image.compress.a> r0 = this.mPhotoInfos.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (Intrinsics.c(r3, r0.next().b) == false) goto L4;
        r0.remove();
        goto L4
    L8:
        com.yy.base.logger.m.l("PublishBBSController", "removePhotoInfos " + r3 + " end size=" + this.mPhotoInfos.size(), new Object[0]);
    }

    private final void reportPublish() {
        if (isTypeText() == false) goto L17;
        if (isTypeImage() == true) goto L10;
        if (isTypeVideo() == true) goto L10;
        int r0 = 1;
    L23:
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r2 = this.mAtUserList;
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L24:
        boolean r5 = false;
        if (r4.hasNext() == false) goto L32;
        Object r6 = r4.next();
        if (((com.yy.hiyo.bbs.base.bean.a) r6).c() != 0) goto L29;
        r5 = true;
    L29:
        if (r5 == false) goto L24;
        r3.add(r6);
        goto L24
    L32:
        if (r3.isEmpty() == false) goto L34;
        String r1 = "0";
    L35:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_but_click").p("send_post_pg_but_type", String.valueOf(r0)).p("if_at_all_fans", r1);
        String r8 = null;
        String r9 = "";
        if (this.mFromType != 30) goto L42;
        com.yy.hiyo.bbs.base.bean.r0 r10 = this.mRoomPostBean;
        if (r10 == null) goto L40;
        String r11 = r10.b();
    L45:
        com.yy.yylite.commonbase.hiido.a r12 = r7.p("room_id", r11);
        com.yy.hiyo.bbs.base.bean.r0 r13 = this.mRoomPostBean;
        if (r13 == null) goto L48;
        r8 = r13.c();
    L48:
        com.yy.yylite.commonbase.hiido.a r14 = r12.p("gid", r8).p("user_role", String.valueOf(this.mUserRole)).p("post_pg_source", com.yy.hiyo.bbs.base.d.a.b(this.mFromType));
        TagBean r15 = this.mTagBean;
        if (r15 == null) goto L54;
        String r16 = r15.getMId();
        if (r16 == null) goto L54;
        r9 = r16;
    L54:
        com.yy.yylite.commonbase.hiido.a r17 = r14.p("tag_id", r9);
        Intrinsics.checkNotNullExpressionValue(r17, "obtain().eventId(\"200368…id\", mTagBean?.mId ?: \"\")");
        com.yy.appbase.extensions.e.b(r17);
        return;
    L40:
        r11 = null;
        goto L45
    L42:
        if (this.mChannelIdList.size() <= 0) goto L44;
        r11 = this.mChannelIdList.get(0);
        goto L45
    L44:
        r11 = "";
        goto L45
    L34:
        r1 = "1";
    L10:
        if (isTypeImage() == false) goto L13;
        r0 = 2;
        goto L23
    L13:
        if (isTypeVideo() == false) goto L15;
        r0 = 3;
        goto L23
    L15:
        r0 = 4;
        goto L23
    L17:
        if (isTypeImage() == false) goto L20;
        r0 = 7;
        goto L23
    L20:
        if (isTypeVideo() == false) goto L22;
        r0 = 9;
        goto L23
    L22:
        r0 = 10;
        goto L23
    }

    private final void requestConfig() {
        ((com.yy.hiyo.bbs.base.service.g) getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class)).mc(this.mConfigCallback, true);
    }

    private final void requestHotTagList() {
        com.yy.hiyo.bbs.base.service.g r0 = (com.yy.hiyo.bbs.base.service.g) getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class);
        if (r0 == null) goto L6;
        r0.Ru(2, new k(this));
        return;
    }

    private final void resetData() {
        this.mPhotoList.clear();
        this.mPhotoEntityList.clear();
        this.mPhotoInfos.clear();
        this.mVideoPath = "";
        this.mCoverPath = "";
        this.mSongIdMtv = "";
        this.mSongName = "";
        this.mVideoFrom = -1;
        this.mLocationShow = false;
        this.mLocationConfigClose = false;
        this.mCityName = "";
        this.mLat = 0.0f;
        this.mLng = 0.0f;
        this.mTagBean = null;
        this.mTempVideoPendingPublish = false;
        this.mTempVideoFile = false;
        this.mContentTypes.clear();
        this.mActivityId = "";
        this.mExtraPublishToolArguments = null;
        this.mNeedPopWithoutVideo = false;
        this.mWindowShown = false;
        this.mIsDeeplinkToPublish = false;
        this.mPreSetMediaInfo = null;
        this.mCoverTimeStamp = 0;
        com.yy.location.d.i(this.mListener);
        com.yy.hiyo.camera.base.a r0 = (com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class);
        if (r0 == null) goto L6;
        r0.kw(null);
        return;
    }

    private final void saveBitmapFile(Bitmap r4) {
        this.mCoverPath = getSnapshotPhotoPath();
        BufferedOutputStream r1 = new BufferedOutputStream(new FileOutputStream(new File(this.mCoverPath)));     // Catch: IOException -> L5
        r4.compress(Bitmap.CompressFormat.JPEG, 100, r1);     // Catch: IOException -> L5
        r1.flush();     // Catch: IOException -> L5
        r1.close();     // Catch: IOException -> L5
        com.yy.base.logger.m.l("PublishBBSController", "saveBitmapFile finish path:" + this.mCoverPath, new Object[0]);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private final void saveDraft(final com.yy.appbase.common.c r4) {
        checkUpdateFinalTag();
        com.yy.base.logger.m.l("PublishBBSController", " saveDraft to database", new Object[0]);
        com.yy.base.taskexecutor.u.q(new z(this, r4));
    }

    private static final void saveDraft$lambda$24(PublishBBSController r11, final com.yy.appbase.common.c r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        SharedPreferences.Editor r0 = com.yy.hiyo.bbs.base.e.a().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("topicDraft", true);
        r0.apply();
        com.yy.appbase.service.o r1 = (com.yy.appbase.service.o) r11.getServiceManager().U(com.yy.appbase.service.o.class);
        BBSDraftDBBean r2 = new BBSDraftDBBean();
        r2.v(r11.mAudioPath);
        r2.H(r11.mVideoPath);
        r2.x(r11.mCoverPath);
        r2.z(r11.mSongIdMtv);
        r2.B(r11.mSongName);
        r2.G(r11.mVideoFrom);
        TagBean r3 = r11.mTagBean;
        if (r3 == null) goto L5;
        Intrinsics.e(r3);
        r2.C(r3.getMText());
        TagBean r4 = r11.mTagBean;
        Intrinsics.e(r4);
        r2.D(r4.getMId());
    L5:
        r2.F(r11.mVideoDuration);
        r2.A(r2.a(kotlin.collections.r.X0(r11.mPhotoList)));
        PublishWindow r5 = r11.mWindow;
        String r6 = null;
        if (r5 == null) goto L14;
        String r7 = r5.getTopicContent();
        if (r7 == null) goto L14;
        if (r7.length() != 0) goto L12;
        boolean r8 = true;
    L13:
        Boolean r9 = Boolean.valueOf(r8);
    L16:
        if (com.yy.appbase.extension.a.a(r9) == true) goto L21;
        PublishWindow r10 = r11.mWindow;
        if (r10 == null) goto L20;
        r6 = r10.getTopicContent();
    L20:
        r2.w(r6);
    L21:
        r2.E(1);
        StringBuilder r13 = new StringBuilder();
        StringBuilder r14 = new StringBuilder();
        StringBuilder r15 = new StringBuilder();
        r11.fixAtListPosition();
        Iterator<T> r16 = r11.mAtUserList.iterator();
    L23:
        if (r16.hasNext() == false) goto L29;
        com.yy.hiyo.bbs.base.bean.a r17 = (com.yy.hiyo.bbs.base.bean.a) r16.next();
        r13.append(r17.b());
        r13.append(",");
        r14.append(r17.c());
        r14.append(",");
        if (r17.a() != null) goto L27;
        int r18 = -1;
    L28:
        r15.append(r18);
        r15.append(",");
        goto L23
    L27:
        Integer r19 = r17.a();
        Intrinsics.e(r19);
        r18 = r19.intValue();
        goto L28
    L29:
        r2.r(r15.toString());
        r2.u(r14.toString());
        r2.s(r13.toString());
        r2.y(System.currentTimeMillis());
        r2.t(r11.mAtType);
        r1.Pk(BBSDraftDBBean.class).U(r2, true);
        com.yy.base.taskexecutor.u.W(new a0(r12));
        return;
    L12:
        r8 = false;
    L14:
        r9 = null;
        goto L16
    }

    private static final void saveDraft$lambda$24$lambda$23(com.yy.appbase.common.c r0) {
        if (r0 == null) goto L5;
        r0.onFinish();
        return;
    }

    private final void showAtContent() {
        if (this.mAtNick.length() <= 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L12;
        if (this.mAtType == 2) goto L13;
    L14:
        addAtUserInfo();
        return;
    L13:
        String r1 = com.yy.base.utils.x0.k(R.string.title_mention_fans_tips);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_mention_fans_tips)");
        this.mAtNick = r1;
        goto L14
    L12:
        if (this.mAtType == 2) goto L13;
        return;
    L5:
        r0 = false;
        goto L7
    }

    private final void showDraft() {
        ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(BBSDraftDBBean.class).F(new o(this));
    }

    private static final void showDraft$lambda$14(final PublishBBSController r12, ArrayList r13) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        Intrinsics.checkNotNullExpressionValue(r13, "datas");
        if ((!r13.isEmpty()) == true) goto L5;
        return;
    L5:
        if ((r13.get(0) instanceof BBSDraftDBBean) == false) goto L71;
        com.yy.base.logger.m.l("PublishBBSController", " need recover from draft", new Object[0]);
        Object r14 = r13.get(0);
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.appbase.data.BBSDraftDBBean");
        final BBSDraftDBBean r15 = (BBSDraftDBBean) r14;
        List<String> r2 = r12.mPhotoList;
        List<String> r3 = r15.b();
        Intrinsics.checkNotNullExpressionValue(r3, "dbBean.convertPhotoList()");
        r2.addAll(r3);
        if (r15.q() == null) goto L10;
        String r4 = r15.q();
        Intrinsics.checkNotNullExpressionValue(r4, "dbBean.videoPath");
        r12.mVideoPath = r4;
        r12.fixVideoInfo(r4);
    L10:
        if (r15.g() == null) goto L13;
        String r5 = r15.g();
        Intrinsics.checkNotNullExpressionValue(r5, "dbBean.audioPath");
        r12.mAudioPath = r5;
    L13:
        if (r15.i() == null) goto L16;
        String r6 = r15.i();
        Intrinsics.checkNotNullExpressionValue(r6, "dbBean.coverUrl");
        r12.mCoverPath = r6;
    L16:
        if (r15.j() == null) goto L19;
        String r7 = r15.j();
        Intrinsics.checkNotNullExpressionValue(r7, "dbBean.mtvSongId");
        r12.mSongIdMtv = r7;
    L19:
        if (r15.k() == null) goto L22;
        String r8 = r15.k();
        Intrinsics.checkNotNullExpressionValue(r8, "dbBean.songName");
        r12.mSongName = r8;
    L22:
        if (r15.p() == (-1)) goto L25;
        r12.mVideoFrom = r15.p();
    L25:
        if (r12.mPhotoList.size() < 9) goto L27;
        final boolean r9 = true;
    L28:
        r12.mPhotoSizeInfos.clear();
        r12.mPhotoInfos.clear();
        r12.mPhotoEntityList.clear();
        if ((!r12.mPhotoList.isEmpty()) == false) goto L43;
        Iterator<String> r10 = r12.mPhotoList.iterator();
    L32:
        if (r10.hasNext() == false) goto L35;
        String r11 = r10.next();
        r12.mPhotoEntityList.add(new com.yy.hiyo.bbs.bussiness.publish.photo.c(r11, false, 2, null));
        com.yy.base.image.compress.a r16 = new com.yy.base.image.compress.a();
        r16.f = r11;
        r16.b = r11;
        r12.mPhotoInfos.add(r16);
        r12.fixPhotoInfo(r12.mPhotoInfos);
        goto L32
    L35:
        if (r12.mPhotoEntityList.size() >= 9) goto L43;
        if (r12.mVideoPath.length() != 0) goto L39;
        boolean r17 = true;
    L40:
        if (r17 == false) goto L43;
        r12.mPhotoEntityList.add(new com.yy.hiyo.bbs.bussiness.publish.photo.a());
        goto L43
    L39:
        r17 = false;
    L43:
        if (r15.m() != null) goto L45;
    L47:
        r12.mVideoDuration = r15.o();
        if (com.yy.base.utils.r.e(r15.c()) == false) goto L50;
    L62:
        r15.e();
        r12.mServiceAtType = r15.e();
        r12.mAtType = r15.e();
        com.yy.base.taskexecutor.u.W(new y(r12, r15, r9));
        return;
    L50:
        if (com.yy.base.utils.r.e(r15.d()) == true) goto L62;
        if (com.yy.base.utils.r.e(r15.f()) == true) goto L62;
        String r18 = r15.c();
        Intrinsics.checkNotNullExpressionValue(r18, "dbBean.atIndexList");
        List r19 = kotlin.text.h.J0(r18, new String[]{","}, false, 0, 6, null);
        String r20 = r15.d();
        Intrinsics.checkNotNullExpressionValue(r20, "dbBean.atNickList");
        List r21 = kotlin.text.h.J0(r20, new String[]{","}, false, 0, 6, null);
        String r22 = r15.f();
        Intrinsics.checkNotNullExpressionValue(r22, "dbBean.atUidList");
        List r23 = kotlin.text.h.J0(r22, new String[]{","}, false, 0, 6, null);
        Iterator r24 = r19.iterator();
    L55:
        if (r24.hasNext() == false) goto L62;
        String r25 = (String) r24.next();
        if (r25.length() <= 0) goto L59;
        boolean r26 = true;
    L60:
        if (r26 == false) goto L55;
        com.yy.hiyo.bbs.base.bean.a r27 = new com.yy.hiyo.bbs.base.bean.a();
        r27.d(Integer.valueOf(Integer.parseInt(r25)));
        r27.e((String) r21.get(r19.indexOf(r25)));
        r27.f(Long.parseLong((String) r23.get(r19.indexOf(r25))));
        r12.mAtUserList.add(r27);
        goto L55
    L59:
        r26 = false;
        goto L60
    L45:
        if (r15.l() == null) goto L47;
        TagBean.a r28 = TagBean.Companion.a();
        String r29 = r15.m();
        Intrinsics.checkNotNullExpressionValue(r29, "dbBean.tagID");
        TagBean.a r30 = r28.Y(r29);
        String r31 = r15.l();
        Intrinsics.checkNotNullExpressionValue(r31, "dbBean.tagContent");
        r12.mTagBean = r30.o0(r31).h();
        goto L47
    L27:
        r9 = false;
        goto L28
    }

    private static final void showDraft$lambda$14$lambda$13(PublishBBSController r10, BBSDraftDBBean r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$dbBean");
        PublishWindow r1 = r10.mWindow;
        String r0 = null;
        if (r1 == null) goto L9;
        String r2 = r11.n();
        String r3 = r11.h();
        List<Object> r4 = r10.mPhotoEntityList;
        String r5 = r10.mCoverPath;
        ArrayList<com.yy.hiyo.bbs.base.bean.a> r8 = r10.mAtUserList;
        StringBuilder r13 = new StringBuilder();
        r13.append('#');
        TagBean r7 = r10.mTagBean;
        if (r7 == null) goto L7;
        String r9 = r7.getMText();
    L8:
        r13.append(r9);
        r1.Ke(r2, r3, r4, r5, false, r12, r8, r13.toString());
        goto L9
    L7:
        r9 = null;
    L9:
        TagBean r14 = r10.mTagBean;
        if (r14 == null) goto L13;
        r0 = r14.getMId();
    L13:
        if (Intrinsics.c(r0, r10.mLocalMtvTagId) == false) goto L17;
        PublishWindow r15 = r10.mWindow;
        if (r15 == null) goto L17;
        r15.zd();
    L17:
        r10.deleteDraft();
        r10.preUploadVideo();
    }

    private final void showPublishPostDialog(BasePostInfo r3, int r4) {
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(this.mContext);
        TagPublishPostDialog r1 = new TagPublishPostDialog();
        r1.k(r3, r4);
        r0.y(r1);
    }

    private final void showWindow() {
        if (this.mWindow != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.mWindow = new PublishWindow(r1, this, "PublishWindow");
    L5:
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L8;
        this.mWindowMgr.n(r0, false);
    L8:
        PublishWindow r2 = this.mWindow;
        if (r2 == null) goto L11;
        r2.Ye(this.mFromType);
    L11:
        this.mWindowMgr.r(this.mWindow, true);
        this.isPendLoadWindow = false;
        init();
        requestConfig();
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_post_pg_show");
        if (TextUtils.isEmpty(this.mActivityId) == true) goto L15;
        r3.p("activity_id", this.mActivityId);
    L15:
        if (this.mFromType != 30) goto L24;
        com.yy.yylite.commonbase.hiido.a r4 = r3.p("text_pg_source", "5");
        com.yy.hiyo.bbs.base.bean.r0 r5 = this.mRoomPostBean;
        String r6 = null;
        if (r5 == null) goto L19;
        String r7 = r5.b();
    L20:
        com.yy.yylite.commonbase.hiido.a r8 = r4.p("room_id", r7);
        com.yy.hiyo.bbs.base.bean.r0 r9 = this.mRoomPostBean;
        if (r9 == null) goto L23;
        r6 = r9.c();
    L23:
        r8.p("gid", r6);
    L35:
        com.yy.yylite.commonbase.hiido.i.O(r3);
        return;
    L19:
        r7 = null;
        goto L20
    L24:
        int r10 = this.jumpToolPageTab;
        if (r10 != 1) goto L27;
        String r11 = "3";
    L34:
        r3.p("text_pg_source", r11);
        goto L35
    L27:
        if (r10 != 2) goto L29;
        r11 = "4";
        goto L34
    L29:
        if (r10 == 4) goto L31;
        r11 = "1";
        goto L34
    L31:
        r11 = "2";
        goto L34
    }

    public static /* synthetic */ void tO(com.yy.appbase.common.c r0) {
        saveDraft$lambda$24$lambda$23(r0);
    }

    private final boolean topicNoEmpty() {
        if (contentIsReallyNOEmpty() == false) goto L5;
    L16:
        return true;
    L5:
        if ((!this.mPhotoList.isEmpty()) == true) goto L16;
        if (this.mAudioPath.length() <= 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == true) goto L16;
        if (this.mVideoPath.length() <= 0) goto L14;
        boolean r1 = true;
    L15:
        if (r1 == true) goto L16;
        return false;
    L14:
        r1 = false;
        goto L15
    L9:
        r0 = false;
        goto L10
    }

    public static /* synthetic */ void uO(PublishBBSController r0, ArrayList r1) {
        showDraft$lambda$14(r0, r1);
    }

    private final void updateLocationClose() {
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.bussiness.publish.h(this));
    }

    private static final void updateLocationClose$lambda$38(PublishBBSController r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.mLocationShow = false;
        r3.mLat = 0.0f;
        r3.mLng = 0.0f;
        r3.mCityName = "";
        PublishWindow r4 = r3.mWindow;
        if (r4 == null) goto L6;
        String r1 = com.yy.base.utils.x0.k(R.string.publish_location_close_tip);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.publish_location_close_tip)");
        r4.ef(r1, false);
        return;
    }

    private final void updateLocationInfo(final com.yy.location.e r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("updateLocationInfo: ");
        if (r5 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("PublishBBSController", r0.toString(), new Object[0]);
        if (r5 == null) goto L10;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.bbs.bussiness.publish.j(this, r5));
        return;
    L10:
        return;
    L5:
        r1 = "city: " + r5.a() + ", long: " + r5.f() + ", lat: " + r5.e();
        goto L6
    }

    private static final void updateLocationInfo$lambda$41$lambda$40(PublishBBSController r7, com.yy.location.e r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$this_apply");
        boolean r1 = false;
        com.yy.base.logger.m.l("PublishBBSController", "updateLocationInfo mLocationShow: " + r7.mLocationShow, new Object[0]);
        if (r7.mLocationShow == true) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r7.mCityName) == false) goto L8;
    L18:
        String r0 = r8.a();
        if (r0 != null) goto L21;
    L24:
        boolean r2 = true;
    L25:
        if (r2 == false) goto L27;
        return;
    L27:
        if (r8.f() != 0.0d) goto L29;
        boolean r3 = true;
    L30:
        if (r3 == false) goto L32;
        return;
    L32:
        if (r8.e() != 0.0d) goto L34;
        r1 = true;
    L34:
        if (r1 == true) goto L41;
        String r4 = r8.a();
        Intrinsics.checkNotNullExpressionValue(r4, "city");
        r7.mCityName = r4;
        r7.mLng = (float) r8.f();
        r7.mLat = (float) r8.e();
        PublishWindow r9 = r7.mWindow;
        if (r9 == null) goto L42;
        String r10 = r8.a();
        Intrinsics.checkNotNullExpressionValue(r10, "city");
        r9.ef(r10, true);
        return;
    L42:
        return;
    L41:
        return;
    L29:
        r3 = false;
        goto L30
    L21:
        if (r0.length() == 0) goto L24;
        r2 = false;
        goto L25
    L8:
        if (r7.mLng != 0.0f) goto L10;
        boolean r5 = true;
    L11:
        if (r5 == true) goto L18;
        if (r7.mLat != 0.0f) goto L15;
        boolean r6 = true;
    L16:
        if (r6 == true) goto L18;
        return;
    L15:
        r6 = false;
        goto L16
    L10:
        r5 = false;
        goto L11
    }

    private final void updateLocationInfoFromIp(final IPInfo r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("updateLocationInfoFromIp: ");
        if (r4 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("PublishBBSController", r0.toString(), new Object[0]);
        if (r4 == null) goto L10;
        com.yy.base.taskexecutor.u.W(new b0(this, r4));
        return;
    L10:
        return;
    L5:
        r1 = "city: " + r4.city + ", long: " + r4.lngwgs + ", lat: " + r4.latwgs;
        goto L6
    }

    private static final void updateLocationInfoFromIp$lambda$43$lambda$42(PublishBBSController r8, IPInfo r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$this_apply");
        com.yy.base.logger.m.l("PublishBBSController", "updateLocationInfoFromIp mLocationShow: " + r8.mLocationShow, new Object[0]);
        if (r8.mLocationShow == true) goto L43;
        return;
    L43:
    L40:
        e = move-exception;
        com.yy.base.logger.m.d("PublishBBSController", "updateLocationInfoFromIp " + Log.getStackTraceString(e), new Object[0]);
        return;
    L6:
        if (TextUtils.isEmpty(r8.mCityName) == false) goto L8;
    L18:
        float r1 = com.yy.base.utils.p1.U(r9.lngwgs);     // Catch: Exception -> L40
        float r6 = com.yy.base.utils.p1.U(r9.latwgs);     // Catch: Exception -> L40
        String r7 = r9.city;     // Catch: Exception -> L40
        if (r7 != null) goto L21;
    L24:
        boolean r10 = true;
    L25:
        if (r10 == false) goto L27;
        return;
    L27:
        if (r1 != 0.0f) goto L29;
        boolean r11 = true;
    L30:
        if (r11 == false) goto L32;
        return;
    L32:
        if (r6 != 0.0f) goto L34;
        boolean r3 = true;
    L35:
        if (r3 == true) goto L47;
        String r4 = r9.city;     // Catch: Exception -> L40
        Intrinsics.checkNotNullExpressionValue(r4, "city");     // Catch: Exception -> L40
        r8.mCityName = r4;     // Catch: Exception -> L40
        r8.mLng = r1;     // Catch: Exception -> L40
        r8.mLat = r6;     // Catch: Exception -> L40
        PublishWindow r12 = r8.mWindow;     // Catch: Exception -> L40
        if (r12 == null) goto L48;
        String r13 = r9.city;     // Catch: Exception -> L40
        Intrinsics.checkNotNullExpressionValue(r13, "city");     // Catch: Exception -> L40
        r12.ef(r13, true);     // Catch: Exception -> L40
        return;
    L48:
        return;
    L47:
        return;
    L34:
        r3 = false;
        goto L35
    L29:
        r11 = false;
        goto L30
    L21:
        if (r7.length() == 0) goto L24;
        r10 = false;
        goto L25
    L8:
        if (r8.mLng != 0.0f) goto L10;
        boolean r2 = true;
    L11:
        if (r2 == true) goto L18;
        if (r8.mLat != 0.0f) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == true) goto L18;
        return;
    L15:
        r5 = false;
        goto L16
    L10:
        r2 = false;
        goto L11
    }

    private final void updatePhotoList(List<String> r12, List<Boolean> r13) {
        boolean r0 = this.mPhotoList.isEmpty();
        this.mPhotoList.addAll(r12);
        if (r0 == false) goto L24;
        ArrayList r1 = new ArrayList();
        int r5 = r12.size();
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L13;
        String r8 = r12.get(r6);
        if (r13 == null) goto L11;
        Boolean r9 = (Boolean) kotlin.collections.r.k0(r13, r6);
        if (r9 == null) goto L11;
        boolean r10 = r9.booleanValue();
    L12:
        r1.add(new com.yy.hiyo.bbs.bussiness.publish.photo.c(r8, r10));
        r6 = r6 + 1;
    L11:
        r10 = true;
        goto L12
    L13:
        this.mPhotoEntityList.addAll(0, r1);
        if (this.mPhotoEntityList.size() >= 9) goto L16;
        this.mIsMaxPhotoSize = false;
    L21:
        PublishWindow r14 = this.mWindow;
        if (r14 == null) goto L44;
        r14.ff(this.mPhotoEntityList);
    L44:
        PublishWindow r15 = this.mWindow;
        if (r15 == null) goto L52;
        if (this.mPhotoList.size() >= 9) goto L49;
        boolean r2 = true;
    L50:
        r15.af(r2, false);
        goto L52
    L49:
        r2 = false;
    L52:
        if ((!r12.isEmpty()) == false) goto L61;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_pic_select_pic_click").p("num", String.valueOf(r12.size())));
        return;
    L61:
        return;
    L16:
        this.mIsMaxPhotoSize = true;
        if (this.mPhotoEntityList.size() < 10) goto L21;
        List<Object> r16 = this.mPhotoEntityList;
        if ((r16.get(r16.size() - 1) instanceof com.yy.hiyo.bbs.bussiness.publish.photo.a) == false) goto L21;
        List<Object> r17 = this.mPhotoEntityList;
        r17.remove(r17.size() - 1);
        goto L21
    L24:
        int r3 = this.mPhotoEntityList.size() - 1;
        int r7 = r12.size();
        int r11 = 0;
    L25:
        if (r11 >= r7) goto L34;
        List<Object> r18 = this.mPhotoEntityList;
        String r19 = r12.get(r11);
        if (r13 == null) goto L31;
        Boolean r110 = (Boolean) kotlin.collections.r.k0(r13, r11);
        if (r110 == null) goto L31;
        boolean r111 = r110.booleanValue();
    L32:
        r18.add(r3, new com.yy.hiyo.bbs.bussiness.publish.photo.c(r19, r111));
        r11 = r11 + 1;
    L31:
        r111 = true;
        goto L32
    L34:
        if (this.mPhotoEntityList.size() < 10) goto L41;
        List<Object> r112 = this.mPhotoEntityList;
        if ((r112.get(r112.size() - 1) instanceof com.yy.hiyo.bbs.bussiness.publish.photo.a) == false) goto L41;
        List<Object> r113 = this.mPhotoEntityList;
        r113.remove(r113.size() - 1);
        PublishWindow r114 = this.mWindow;
        if (r114 == null) goto L40;
        r114.ff(this.mPhotoEntityList);
    L40:
        this.mIsMaxPhotoSize = true;
    L41:
        PublishWindow r115 = this.mWindow;
        if (r115 == null) goto L44;
        r115.Ae(r3, r12.size());
        goto L44
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void updatePhotoList$default(PublishBBSController r0, List r1, List r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.updatePhotoList(r1, r2);
    }

    public static /* synthetic */ void vO(PublishBBSController r0, BBSDraftDBBean r1, boolean r2) {
        showDraft$lambda$14$lambda$13(r0, r1, r2);
    }

    public static /* synthetic */ void wO(PublishBBSController r0) {
        abandonPreUploadVideoAndDeleteDraft$lambda$19(r0);
    }

    public static /* synthetic */ void xO(PublishBBSController r0, com.yy.hiyo.bbs.base.bean.b r1) {
        mConfigCallback$lambda$0(r0, r1);
    }

    public static /* synthetic */ void yO(PublishBBSController r0) {
        handleLocation$lambda$37(r0);
    }

    public static /* synthetic */ void zO(PublishBBSController r0) {
        updateLocationClose$lambda$38(r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void addMorePhoto() {
        openHagoAlbum(new com.yy.appbase.permission.i(3));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_post_pg_but_click").p("send_class_enter", "1").p("send_post_pg_but_type", "2"));
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void deleteAudioRecord() {
        this.mAudioPath = "";
        onContentChange();
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void deletePhoto(@NotNull final com.yy.hiyo.bbs.bussiness.publish.photo.c r8) {
        Intrinsics.checkNotNullParameter(r8, "photoEntity");
        PostPublishUtil.deleteUsePhotoStickerId(r8.b());
        boolean r1 = true;
        if (this.mPhotoList.size() > 1) goto L5;
        this.mPhotoList.remove(r8.b());
        removePhotoInfos(r8.b());
        this.mPhotoEntityList.clear();
        this.mPhotoInfos.clear();
        this.mPhotoEntityList.add(new com.yy.hiyo.bbs.bussiness.publish.photo.a());
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L28;
        r0.ff(this.mPhotoEntityList);
    L28:
        PublishWindow r2 = this.mWindow;
        if (r2 != null) goto L31;
    L35:
        checkNeedDeleteFile(r8.b());
        return;
    L31:
        if (this.mPhotoList.size() < 9) goto L34;
        r1 = false;
    L34:
        r2.af(r1, false);
        goto L35
    L5:
        if (this.mIsMaxPhotoSize == false) goto L10;
        removeOnlyOne(this.mPhotoList, new AnonymousClass1(r8));
        removePhotoInfos(r8.b());
        this.mPhotoEntityList.remove(r8);
        this.mPhotoEntityList.add(new com.yy.hiyo.bbs.bussiness.publish.photo.a());
        PublishWindow r3 = this.mWindow;
        if (r3 == null) goto L9;
        r3.ff(this.mPhotoEntityList);
    L9:
        this.mIsMaxPhotoSize = false;
        goto L28
    L10:
        int r4 = -1;
        Iterator<T> r5 = this.mPhotoEntityList.iterator();
        int r6 = 0;
    L12:
        if (r5.hasNext() == false) goto L20;
        Object r7 = r5.next();
        int r9 = r6 + 1;
        if (r6 >= 0) goto L17;
        kotlin.collections.r.v();
    L17:
        if (Intrinsics.c(r8, r7) == false) goto L19;
        r4 = r6;
    L19:
        r6 = r9;
        goto L12
    L20:
        if (r4 >= 0) goto L22;
        return;
    L22:
        removeOnlyOne(this.mPhotoList, new AnonymousClass3(r8));
        removePhotoInfos(r8.b());
        this.mPhotoEntityList.remove(r4);
        PublishWindow r10 = this.mWindow;
        if (r10 == null) goto L28;
        r10.yd(r4);
        goto L28
    }

    public void deleteVideoRecord() {
        String r0 = this.mVideoPath;
        String r1 = this.mCoverPath;
        com.yy.hiyo.bbs.bussiness.publish.g r2 = com.yy.hiyo.bbs.bussiness.publish.g.a;
        r2.e(r0);
        r2.g(r1);
        this.mVideoPath = "";
        this.mCoverPath = "";
        this.mSongIdMtv = "";
        this.mSongName = "";
        this.mVideoFrom = -1;
        onContentChange();
        if (this.mPhotoEntityList.isEmpty() == false) goto L7;
        this.mPhotoEntityList.add(new com.yy.hiyo.bbs.bussiness.publish.photo.a());
        PublishWindow r3 = this.mWindow;
        if (r3 == null) goto L7;
        r3.ff(this.mPhotoEntityList);
    L7:
        closeWindowIfOnlyVideo();
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        super.destroy();
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).Zq();
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void freshMTVTagBean() {
        TagBean.a r0 = TagBean.Companion.a();
        String r1 = com.yy.base.utils.x0.k(R.string.bbs_mtv_tag_name);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.bbs_mtv_tag_name)");
        this.mTagBean = r0.o0(r1).Y(this.mLocalMtvTagId).h();
    }

    @NotNull
    public final String getMLocalMtvTagId() {
        return this.mLocalMtvTagId;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public int getTagIndex(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "mention");
        Iterator<? extends Object> r0 = this.mTagList.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L22;
        Object r3 = r0.next();
        if ((r3 instanceof TagBean) == false) goto L18;
        TagBean r4 = (TagBean) r3;
        if (com.yy.base.utils.p1.k(r4.getMText(), r7) == false) goto L10;
    L11:
        String r5 = r4.getMId();
        TagBean r6 = this.mTagBean;
        if (r6 == null) goto L14;
        String r8 = r6.getMId();
    L16:
        if (Intrinsics.c(r5, r8) == false) goto L18;
        boolean r9 = true;
    L19:
        if (r9 == true) goto L26;
        r2 = r2 + 1;
        goto L4
    L26:
        return r2;
    L14:
        r8 = null;
        goto L16
    L10:
        if (com.yy.base.utils.p1.k('#' + r4.getMText(), r7) == true) goto L11;
    L18:
        r9 = false;
        goto L19
    L22:
        return -1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void getValidActivityTagGuide(@NotNull final com.yy.appbase.callback.b<com.yy.hiyo.bbs.base.bean.v0> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.bbs.base.service.g r0 = (com.yy.hiyo.bbs.base.service.g) getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class);
        if (r0 == null) goto L6;
        r0.mc(new v(r3), true);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void goSelectVideoCover() {
        if (TextUtils.isEmpty(this.mVideoPath) == false) goto L5;
    L13:
        com.yy.base.logger.m.l("PublishBBSController", "Argument error " + this.mVideoPath + ' ' + this.mVideoDuration, new Object[0]);
        return;
    L5:
        if (this.mVideoHeight == 0) goto L13;
        if (this.mVideoWidth == 0) goto L13;
        if (this.mVideoDuration == 0) goto L13;
        Bundle r0 = new Bundle();
        r0.putString("extra_video_path", this.mVideoPath);
        r0.putString("extra_video_cover_path", this.mCoverPath);
        r0.putInt("extra_video_height", this.mVideoHeight);
        r0.putInt("extra_video_width", this.mVideoWidth);
        r0.putLong("extra_video_cover_timestamp", this.mCoverTimeStamp);
        r0.putLong("extra_video_during", ((long) this.mVideoDuration) * 1000);
        com.yy.framework.core.v.r().e(com.yy.appbase.a.Q, r0);
        registerMessage(com.yy.appbase.a.z);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "cover_edit_click").p("post_pg_source", com.yy.hiyo.bbs.base.d.a.b(this.mFromType)));
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void handleLocation(boolean r7) {
        com.yy.base.logger.m.l("PublishBBSController", "handleLocation open: " + r7 + ", mLocationConfigClose: " + this.mLocationConfigClose, new Object[0]);
        if (this.mLocationShow == r7) goto L10;
        SharedPreferences.Editor r0 = com.yy.hiyo.bbs.base.e.a().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("bbs_topic_location_close", !r7);
        r0.apply();
        this.mLocationConfigClose = !r7;
        if (r7 == false) goto L7;
        com.yy.base.taskexecutor.u.q(new s(this));
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_post_pg_but_click").p("send_post_pg_but_type", "6");
        String r1 = "1";
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("switcht_type", r1));
        return;
    L7:
        updateLocationClose();
        r8 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_post_pg_but_click").p("send_post_pg_but_type", "6");
        r1 = "-1";
        goto L8
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r5);
        int r0 = r5.what;
        if (r0 != com.yy.appbase.a.v) goto L6;
        handleOpenPublishWindow(r5);
        return;
    L6:
        if (r0 == com.yy.appbase.a.y) goto L46;
        boolean r2 = true;
        if (r0 != com.yy.hiyo.camera.base.ablum_select.a.d) goto L19;
        int r1 = r5.arg1;
        if (r1 != 0) goto L14;
        Object r6 = r5.obj;
        if ((r6 instanceof com.yy.base.image.compress.a) == false) goto L47;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.base.image.compress.BasicMediaInfo");
        com.yy.base.image.compress.a r7 = (com.yy.base.image.compress.a) r6;
        this.mVideoDuration = r7.e;
        this.mVideoBitrate = r7.g;
        this.mVideoCodec = r7.h;
        this.mVideoWidth = r7.c;
        this.mVideoHeight = r7.d;
        com.yy.base.logger.m.d("PublishBBSController", "select video callback info", new Object[0]);
        preUploadVideo();
        return;
    L47:
        return;
    L14:
        if (r1 == 1) goto L16;
        return;
    L16:
        if ((r5.obj instanceof ArrayList) == false) goto L50;
        this.mPhotoSizeInfos.clear();
        List<com.yy.base.image.compress.a> r3 = this.mPhotoSizeInfos;
        Object r8 = r5.obj;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.collections.Collection<com.yy.base.image.compress.BasicMediaInfo>");
        r3.addAll((Collection) r8);
        com.yy.base.logger.m.l("PublishBBSController", "select photo callback size info " + this.mPhotoSizeInfos, new Object[0]);
        return;
    L50:
        return;
    L19:
        if (r0 != com.yy.framework.core.d.GET_CHANNEL_SELECED) goto L33;
        Bundle r9 = r5.getData();
        if (r9 == null) goto L52;
        ArrayList<String> r10 = r9.getStringArrayList(RemoteMessageConst.Notification.CHANNEL_ID);
        if (r10 != null) goto L25;
        r10 = new ArrayList();
    L25:
        this.mChannelIdList = r10;
        if (r10.size() > 0) goto L29;
        r2 = false;
    L29:
        PublishWindow r11 = this.mWindow;
        if (r11 == null) goto L53;
        r11.bf(r2);
        return;
    L53:
        return;
    L52:
        return;
    L33:
        if (r0 != com.yy.appbase.a.K) goto L36;
        com.yy.base.taskexecutor.u.X(new n(this), 100);
        return;
    L36:
        if (r0 != com.yy.appbase.a.z) goto L56;
        Object r4 = r5.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.String");
        String r12 = (String) r4;
        if (Intrinsics.c(r12, this.mCoverPath) == false) goto L40;
        return;
    L40:
        if (new File(r12).exists() == false) goto L58;
        com.yy.hiyo.bbs.bussiness.publish.g r13 = com.yy.hiyo.bbs.bussiness.publish.g.a;
        r13.g(this.mCoverPath);
        r13.k(r12);
        this.mCoverPath = r12;
        this.mCoverTimeStamp = r5.arg1;
        PublishWindow r14 = this.mWindow;
        if (r14 == null) goto L59;
        r14.Xe(r12);
        return;
    L59:
        return;
    L58:
        return;
    L56:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public boolean hasDirectGoToolPage() {
        if (this.jumpToolPageTab == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public boolean hasVideo() {
        return isTypeVideo();
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void jumpPhotoPreviewPage(@NotNull com.yy.hiyo.bbs.bussiness.publish.photo.c r7) {
        Intrinsics.checkNotNullParameter(r7, "photoEntity");
        if (this.mPhotoPreviewWindow != null) goto L5;
        this.mPhotoPreviewWindow = new PhotoPreviewWindow(this.mContext, new e(this, r7), this, "BBSPublishPhotoPreview");
    L5:
        PhotoPreviewWindow r0 = this.mPhotoPreviewWindow;
        if (r0 == null) goto L8;
        this.mWindowMgr.n(r0, false);
    L8:
        this.mWindowMgr.r(this.mPhotoPreviewWindow, true);
        int r1 = this.mPhotoEntityList.indexOf(r7);
        PhotoPreviewWindow r2 = this.mPhotoPreviewWindow;
        if (r2 == null) goto L12;
        String r3 = r7.b();
        StringBuilder r4 = new StringBuilder();
        r4.append('(');
        r4.append(r1 + 1);
        r4.append('/');
        r4.append(this.mPhotoList.size());
        r4.append(')');
        r2.Bc(r3, r4.toString(), r7.a());
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void jumpVideoPlayPage() {
        boolean r1 = true;
        if (this.mVideoPath.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L20;
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.A;
        Bundle r3 = new Bundle();
        r3.putString(RemoteMessageConst.Notification.URL, this.mVideoPath);
        if (this.mCoverPath.length() > 0) goto L11;
        r1 = false;
    L11:
        if (r1 == false) goto L13;
        r3.putString("cover_url", this.mCoverPath);
    L13:
        int r4 = this.mVideoWidth;
        if (r4 <= 0) goto L18;
        int r5 = this.mVideoHeight;
        if (r5 <= 0) goto L18;
        r3.putFloat("ratio", r4 / r5);
    L18:
        r3.putFloat("width", this.mVideoWidth);
        r3.putFloat("height", this.mVideoHeight);
        r3.putInt("dataSource", 2);
        r2.obj = r3;
        sendMessage(r2);
        return;
    L20:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r9) {
        super.notify(r9);
        String r0 = null;
        if (r9 == null) goto L5;
        Integer r1 = Integer.valueOf(r9.a);
    L6:
        int r2 = com.yy.framework.core.e.j;
        if (r1 != null) goto L10;
    L13:
        int r3 = com.yy.framework.core.e.s;
        if (r1 != null) goto L17;
    L21:
        com.yy.hiyo.bbs.a1 r4 = com.yy.hiyo.bbs.a1.a;
        int r5 = r4.m();
        if (r1 != null) goto L25;
        return;
    L25:
        if (r1.intValue() != r5) goto L55;
        Object r10 = r9.b;
        if ((r10 instanceof com.yy.hiyo.bbs.h1) == false) goto L56;
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.bbs.PublishNotificationObj");
        com.yy.hiyo.bbs.h1 r11 = (com.yy.hiyo.bbs.h1) r10;
        Function1<? super com.yy.hiyo.bbs.h1, Unit> r6 = this.mMsgCallback;
        if (r6 == null) goto L31;
        r6.invoke(r11);
    L31:
        clearAtInfo();
        if (com.yy.hiyo.bbs.i1.a(r11) == false) goto L34;
        this.mPublishing = true;
    L35:
        BasePostInfo r7 = r11.b();
        if (r7 == null) goto L39;
        r0 = r7.getJumpUrl();
    L39:
        if (r11.c() == 2) goto L41;
    L45:
        int r8 = this.mFromType;
        if (r8 == 7) goto L50;
        if (r8 == 31) goto L50;
        return;
    L50:
        if (r11.c() != 2) goto L58;
        showPublishPostDialog(r11.b(), this.mFromType);
        return;
    L58:
        return;
    L41:
        if (com.yy.base.utils.p1.G(r0) == false) goto L45;
        com.yy.base.logger.m.l("PublishBBSController", "jump to url:" + r0, new Object[0]);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "get_reward_show"));
        com.yy.appbase.service.i0 r12 = (com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class);
        if (r12 == null) goto L45;
        r12.nO(r0);
        goto L45
    L34:
        this.mPublishing = false;
        com.yy.framework.core.z.i().t(r4.m(), this);
        this.mMsgCallback = null;
        goto L35
    L56:
        return;
    L55:
        return;
    L17:
        if (r1.intValue() != r3) goto L21;
        if (com.yy.appbase.account.b.n() <= 0) goto L54;
        Runnable r13 = new com.yy.hiyo.bbs.bussiness.publish.l(this);
    L12:
        com.yy.base.taskexecutor.u.r(r13, 1000);
        return;
    L54:
        return;
    L10:
        if (r1.intValue() != r2) goto L13;
        com.yy.base.logger.m.l("PublishBBSController", "N_STARTUP_FINISHED_AFTER_3_SECONDS", new Object[0]);
        r13 = new com.yy.hiyo.bbs.bussiness.publish.k(this);
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    public void onAddTopicGuideClick() {
        openTopicSource(FromType.ADD_TAG_GUIDE);
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBack() {
        com.yy.hiyo.bbs.base.callback.m.a.a(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void onBackspacePress() {
        if (topicNoEmpty() == false) goto L7;
        com.yy.base.logger.m.l("PublishBBSController", " need show draft dialog", new Object[0]);
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L10;
        r0.Re(new C40181(this), new AnonymousClass2(this));
    L10:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_back_but_click"));
        return;
    L7:
        finishWindow();
        Function1<? super com.yy.hiyo.bbs.h1, Unit> r1 = this.mMsgCallback;
        if (r1 == null) goto L10;
        r1.invoke(new com.yy.hiyo.bbs.h1(5, null, this.mFromType));
        goto L10
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBbsMentionAllFetch(int r1, int r2, int r3, @Nullable BasePostInfo r4, @NotNull CharSequence r5) {
        com.yy.hiyo.bbs.base.callback.m.a.b(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onBbsMentionDataFetch(long r1, @NotNull String r3, int r4, int r5, @Nullable BasePostInfo r6, @NotNull CharSequence r7) {
        com.yy.hiyo.bbs.base.callback.m.a.c(this, r1, r3, r4, r5, r6, r7);
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void onContentChange() {
        PublishWindow r0 = this.mWindow;
        if (r0 == null) goto L41;
        boolean r2 = false;
        if (isAllTypesValid() == false) goto L16;
        if (isTypeImage() == false) goto L9;
    L14:
        boolean r1 = true;
    L19:
        com.yy.hiyo.bbs.bussiness.publish.b.a.a(r0, r1, null, 2, null);
    L31:
        if (isValidType(PostDefine$PublishType.IMG) == true) goto L35;
        if (isValidType(PostDefine$PublishType.VIDEO) == true) goto L35;
    L39:
        r0.af(r2, r2);
        return;
    L35:
        if (isTypeVideo() == true) goto L39;
        if (this.mPhotoList.size() >= 9) goto L39;
        r2 = true;
        goto L39
    L9:
        if (isTypeText() == true) goto L14;
        if (isTypeVideo() == true) goto L14;
        r1 = false;
        goto L19
    L16:
        if (isTypeImage() == false) goto L21;
        PostDefine$PublishType r3 = PostDefine$PublishType.IMG;
    L18:
        r1 = isValidType(r3);
        goto L19
    L21:
        if (isTypeVideo() == false) goto L24;
        r3 = PostDefine$PublishType.VIDEO;
        goto L18
    L24:
        if (isTypeText() == true) goto L26;
    L28:
        boolean r4 = false;
    L29:
        Object r5 = CommonExtensionsKt.y(canImgOrVideoEmpty(), "", this.tipsImgVideoEmpty);
        Intrinsics.checkNotNullExpressionValue(r5, "canImgOrVideoEmpty().to(\"\", tipsImgVideoEmpty)");
        r0.R1(r4, (String) r5);
        goto L31
    L26:
        if (isValidType(PostDefine$PublishType.TEXT) == false) goto L28;
        r4 = true;
        goto L29
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void onContentTopTag() {
        openTopicSource(FromType.POST_EDITOR);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("tagsquare_source", "1"));
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onMentionAllFetch(int r3, int r4) {
        this.mAtUid = 0;
        this.mAtFrom = r3;
        this.mAtType = r4;
        this.mServiceAtType = r4;
        showAtContent();
    }

    @Override // com.yy.hiyo.bbs.base.callback.m
    public void onMentionDataFetch(long r2, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "atNick");
        this.mAtUid = r2;
        this.mAtNick = r4;
        this.mAtFrom = r5;
        this.mAtType = 1;
        showAtContent();
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void onMoreTopicClick() {
        openTopicSource(FromType.POST_EDITOR);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("tagsquare_source", "2"));
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void onPublishSyncMethod(int r1) {
        this.mPublishVisiblity = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void onTagAdded(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        boolean r0 = false;
        if (com.yy.base.utils.d1.l("key_post_tag_waring_show_times", 0) >= 3) goto L5;
    L4:
        onTagAdded$showTagWaringTextOneDayWithAb(this);
        return;
    L5:
        com.yy.hiyo.bbs.base.service.g r4 = (com.yy.hiyo.bbs.base.service.g) getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class);
        if (r4 == null) goto L14;
        LiveData<com.yy.hiyo.bbs.base.bean.b> r5 = r4.w1();
        if (r5 == null) goto L14;
        com.yy.hiyo.bbs.base.bean.b r6 = r5.f();
        if (r6 == null) goto L14;
        if (r6.x() != true) goto L14;
        r0 = true;
    L14:
        if (r0 == true) goto L4;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r2) {
        super.onWindowAttach(r2);
        if ((this.mContext instanceof Activity) == false) goto L6;
        getActivity().getWindow().setSoftInputMode(16);
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        com.yy.framework.core.ui.f r0 = this.mWindowMgr;
        if (r0 == null) goto L5;
        AbstractWindow r1 = r0.f();
    L7:
        if ((r1 instanceof PhotoPreviewWindow) == true) goto L11;
        onBackspacePress();
        return true;
    L11:
        return super.onWindowBackKeyEvent();
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r4) {
        super.onWindowDetach(r4);
        if (Intrinsics.c(r4, this.mWindow) == false) goto L5;
    L6:
        resetData();
        this.mWindow = null;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.R);
    L8:
        if ((this.mContext instanceof Activity) == false) goto L11;
        getActivity().getWindow().setSoftInputMode(32);
    L11:
        if (Intrinsics.c(r4, this.mPhotoPreviewWindow) == false) goto L14;
        this.mPhotoPreviewWindow = null;
        return;
    L14:
        return;
    L5:
        if ((r4 instanceof PublishWindow) == false) goto L8;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void openAtWindow(int r4) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("at_from", r4);
        r1.putInt("at_source", 1);
        r1.putSerializable("at_callback", this);
        r1.putInt("input_show_from", 1);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.C0726a.l;
        com.yy.framework.core.v.r().v(r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void openHagoAlbum(@Nullable com.yy.appbase.permission.i r8) {
        int r2 = 0;
        if (this.mVideoPath.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L29;
        boolean r1 = !this.mPhotoList.isEmpty();
        AlbumConfig r3 = new AlbumConfig();
        r3.maxCount = 9 - this.mPhotoList.size();
        int r4 = 5;
        if (r1 == false) goto L11;
    L24:
        r3.type = r4;
        r3.styleType = 2;
        r3.mFocusMediaTab = 4;
        if (r1 == false) goto L27;
        r2 = 12;
    L27:
        r3.mMediaMode = r2;
        Map<String, Object> r5 = r3.toolMap;
        Intrinsics.checkNotNullExpressionValue(r5, "toolMap");
        r5.put("TOOL_RECORD_EXIT_CHANNEL", Boolean.FALSE);
        openHagoAlbum(r3, r8);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_post_pg_but_click").p("send_class_enter", "2").p("send_post_pg_but_type", "2"));
        return;
    L11:
        if (isAllTypesValid() == false) goto L13;
    L12:
        r4 = 6;
        goto L24
    L13:
        PostDefine$PublishType r6 = PostDefine$PublishType.IMG;
        if (isValidType(r6) == false) goto L19;
        if (isValidType(PostDefine$PublishType.VIDEO) == true) goto L12;
    L19:
        if (isValidType(r6) == true) goto L24;
        if (isValidType(PostDefine$PublishType.VIDEO) == false) goto L12;
        r4 = 3;
        goto L24
    L29:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void playAudioRecord() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void publish(boolean r26) {
        if (com.yy.base.utils.network.g.N(this.mContext) == false) goto L79;
        checkUpdateFinalTag();
        com.yy.framework.core.z.i().p(com.yy.hiyo.bbs.a1.a.m(), this);
        this.mPublishing = true;
        if (this.mVideoPath.length() <= 0) goto L7;
        boolean r2 = true;
    L9:
        if (r2 == true) goto L11;
    L16:
        n0 r3 = n0.j.a();
        ArrayList r6 = new ArrayList();
        if ((!this.mPhotoInfos.isEmpty()) == true) goto L19;
    L23:
        Iterator<com.yy.base.image.compress.a> r5 = this.mPhotoInfos.iterator();
    L25:
        if (r5.hasNext() == false) goto L27;
        com.yy.base.image.compress.a r7 = r5.next();
        com.yy.base.logger.m.l("PublishBBSController", "publish photoInfo size:" + r7.c + ',' + r7.d, new Object[0]);
        String r11 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r11, "photoInfo.compressPath");
        r6.add(new com.yy.hiyo.bbs.bussiness.publish.data.f(r11, r7.c, r7.d, 0, "", ""));
        goto L25
    L27:
        com.yy.hiyo.bbs.bussiness.publish.data.e r8 = getVideoInfo();
        com.yy.hiyo.bbs.bussiness.publish.data.d r10 = new com.yy.hiyo.bbs.bussiness.publish.data.d(this.mLng, this.mLat, this.mCityName);
        ArrayList r13 = new ArrayList();
        if ((!this.mChannelIdList.isEmpty()) == false) goto L30;
        r13.addAll(this.mChannelIdList);
    L30:
        ArrayList r14 = new ArrayList();
        ArrayList r15 = new ArrayList();
        ArrayList r12 = new ArrayList();
        fixAtListPosition();
        PublishWindow r9 = this.mWindow;
        if (r9 == null) goto L33;
        String r16 = r9.getTopicText();
    L35:
        if (com.yy.base.utils.r.e(r16) == true) goto L54;
        StringBuilder r17 = new StringBuilder();
        r17.append("publish TopicText Size = ");
        PublishWindow r18 = this.mWindow;
        if (r18 == null) goto L39;
        String r19 = r18.getTopicText();
    L40:
        r17.append(r19);
        r17.append(' ');
        com.yy.base.logger.m.b("PublishBBSController", r17.toString(), new Object[0]);
        Iterator<T> r4 = this.mAtUserList.iterator();
    L42:
        if (r4.hasNext() == false) goto L54;
        com.yy.hiyo.bbs.base.bean.a r20 = (com.yy.hiyo.bbs.base.bean.a) r4.next();
        Integer r21 = r20.a();
        Intrinsics.e(r21);
        int r22 = r21.intValue();
        PublishWindow r23 = this.mWindow;
        if (r23 == null) goto L46;
        String r24 = r23.getTopicText();
    L47:
        Intrinsics.e(r24);
        if (r22 < r24.length()) goto L42;
        Integer r25 = r20.a();
        Intrinsics.e(r25);
        int r27 = r25.intValue();
        PublishWindow r28 = this.mWindow;
        if (r28 == null) goto L52;
        String r29 = r28.getTopicText();
    L53:
        Intrinsics.e(r29);
        r20.d(Integer.valueOf((r27 - r29.length()) - 1));
        goto L42
    L52:
        r29 = null;
        goto L53
    L46:
        r24 = null;
        goto L47
    L39:
        r19 = null;
    L54:
        Iterator<T> r30 = this.mAtUserList.iterator();
    L56:
        if (r30.hasNext() == false) goto L58;
        com.yy.hiyo.bbs.base.bean.a r31 = (com.yy.hiyo.bbs.base.bean.a) r30.next();
        r14.add(Long.valueOf(r31.c()));
        r15.add(r31.b());
        Integer r32 = r31.a();
        Intrinsics.e(r32);
        r12.add(r32);
        goto L56
    L58:
        PublishWindow r33 = this.mWindow;
        if (r33 == null) goto L61;
        String r34 = r33.getPublishTopicContent();
    L62:
        TagBean r35 = this.mTagBean;
        int r36 = this.mFromType;
        String r1 = this.mActivityId;
        int r37 = this.mServiceAtType;
        int r38 = this.mPublishVisiblity;
        if (this.mChannelIdList.size() <= 0) goto L65;
        String r110 = this.mChannelIdList.get(0);
    L66:
        Intrinsics.checkNotNullExpressionValue(r110, "if (mChannelIdList.size …mChannelIdList[0] else \"\"");
        String r210 = String.valueOf(this.mUserRole);
        int r39 = this.mProduceMode;
        com.yy.hiyo.bbs.base.bean.r0 r40 = this.mRoomPostBean;
        if (r40 == null) goto L72;
        String r41 = r40.b();
        if (r41 == null) goto L72;
        String r211 = r41;
    L73:
        com.yy.hiyo.bbs.bussiness.publish.data.c r42 = new com.yy.hiyo.bbs.bussiness.publish.data.c(r6, r8, r34, r35, r10, r36, r1, r13, r14, r12, r15, r37, r38, r110, r210, r39, r211);
        AbstractWindow r43 = this.mWindowMgr.h(this.mWindow);
        reportPublish();
        finishWindow();
        if (this.mFromType != 10) goto L77;
        if (r43 == null) goto L77;
        this.mWindowMgr.p(false, r43);
        int r44 = 1;
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
    L78:
        r3.E(r42, r26);
        PushPermissionTipManager.h(PushPermissionTipManager.Source.BBS, null, 2, null);
        com.yy.hiyo.report.base.a r45 = (com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
        PunishType[] r46 = new PunishType[r44];
        r46[0] = PunishType.PT_BAN_USER_POST;
        r45.om(r46);
        return;
    L77:
        r44 = 1;
    L72:
        r211 = "";
        goto L73
    L65:
        r110 = "";
        goto L66
    L61:
        r34 = null;
        goto L62
    L33:
        r16 = null;
        goto L35
    L19:
        if (((com.yy.base.image.compress.a) kotlin.collections.r.h0(this.mPhotoInfos)).c != 0) goto L21;
    L22:
        compoundPhotoInfos();
        goto L23
    L21:
        if (((com.yy.base.image.compress.a) kotlin.collections.r.h0(this.mPhotoInfos)).d != 0) goto L23;
    L11:
        if (this.mTempVideoFile == false) goto L16;
        com.yy.base.logger.m.l("PublishBBSController", "waiting export video finish!", new Object[0]);
        this.mTempVideoPendingPublish = true;
        PublishWindow r47 = this.mWindow;
        if (r47 == null) goto L88;
        r47.Oe();
        return;
    L88:
        return;
    L7:
        r2 = false;
        goto L9
    L79:
        ToastUtils.l(this.mContext, R.string.network_error);
    }

    public void removeMTVTagBean() {
        this.mTagBean = null;
    }

    public void requestKeywordTagList(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "keyword");
        if (Intrinsics.c(r5, this.mRequestingKeywordTag) == false) goto L5;
        return;
    L5:
        this.mRequestingKeywordTag = r5;
        com.yy.base.logger.m.l("PublishBBSController", "requestKeywordTagList request", new Object[0]);
        ((com.yy.hiyo.bbs.base.service.j) getServiceManager().U(com.yy.hiyo.bbs.base.service.j.class)).GA("", r5, 1, new l(this));
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void saveAudioRecord() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void setSyncChannel(boolean r4) {
        Message r5 = Message.obtain();
        r5.what = com.yy.framework.core.d.OPEN_MY_CHANNEL_LIST;
        Bundle r0 = new Bundle();
        checkUpdateFinalTag();
        r0.putSerializable(RemoteMessageConst.Notification.TAG, this.mTagBean);
        r0.putStringArrayList("channelIdList", this.mChannelIdList);
        r5.setData(r0);
        sendMessage(r5);
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.a
    public void setTagBean(@NotNull TagBean r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        com.yy.hiyo.bbs.b1.a.b(r3.getMId());
        this.mTagBean = r3;
    }

    public void startAudioRecord() {
    }
}
