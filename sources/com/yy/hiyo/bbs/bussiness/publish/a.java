package com.yy.hiyo.bbs.bussiness.publish;

import com.yy.hiyo.bbs.base.bean.TagBean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends com.yy.framework.core.ui.g0 {

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.publish.a$a, reason: collision with other inner class name */
    public static final class C1113a {
        public static /* synthetic */ void a(a r0, com.yy.appbase.permission.i r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.openHagoAlbum(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openHagoAlbum");
        }
    }

    void addMorePhoto();

    void deleteAudioRecord();

    void deletePhoto(@NotNull com.yy.hiyo.bbs.bussiness.publish.photo.c r1);

    void freshMTVTagBean();

    int getTagIndex(@NotNull String r1);

    void getValidActivityTagGuide(@NotNull com.yy.appbase.callback.b<com.yy.hiyo.bbs.base.bean.v0> r1);

    void goSelectVideoCover();

    void handleLocation(boolean r1);

    boolean hasDirectGoToolPage();

    boolean hasVideo();

    void jumpPhotoPreviewPage(@NotNull com.yy.hiyo.bbs.bussiness.publish.photo.c r1);

    void jumpVideoPlayPage();

    void onBackspacePress();

    void onContentChange();

    void onContentTopTag();

    void onMoreTopicClick();

    void onPublishSyncMethod(int r1);

    void onTagAdded(@NotNull String r1);

    void openAtWindow(int r1);

    void openHagoAlbum(@Nullable com.yy.appbase.permission.i r1);

    void publish(boolean r1);

    void saveAudioRecord();

    void setSyncChannel(boolean r1);

    void setTagBean(@NotNull TagBean r1);
}
