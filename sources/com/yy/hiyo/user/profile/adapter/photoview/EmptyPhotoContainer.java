package com.yy.hiyo.user.profile.adapter.photoview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.m;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class EmptyPhotoContainer extends YYFrameLayout {

    @NotNull
    public static final a c = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public EmptyPhotoContainer(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public EmptyPhotoContainer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public EmptyPhotoContainer(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = k.b(new EmptyPhotoContainer$addContainer$2(this));
        this.b = k.b(new EmptyPhotoContainer$noAlbumDefaultImage$2(this));
        View.inflate(r2, R.layout.layout_empty_photo_container, this);
    }

    public static /* synthetic */ void gc(boolean r0, m r1, View r2) {
        jc(r0, r1, r2);
    }

    private final int getDefaultBgHeight() {
        return (a1.f().m() * 250) / 360;
    }

    private static final void jc(boolean r2, m r3, View r4) {
        if (r2 == false) goto L5;
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_USER_PHOTO});
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).OI("FTAddAvatarProfile", r3, 2, 1.2857143f);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "empty_album_bg_click"));
        return;
    }

    @NotNull
    public final YYLinearLayout getAddContainer() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-addContainer>(...)");
        return (YYLinearLayout) r0;
    }

    @NotNull
    public final RecycleImageView getNoAlbumDefaultImage() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-noAlbumDefaultImage>(...)");
        return (RecycleImageView) r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void hc(long r5, @Nullable final m r7) {
        int r0 = 0;
        com.yy.base.logger.m.l("EmptyPhotoContainer", "initAlbumEmpty", new Object[0]);
        if (r5 != com.yy.appbase.account.b.n()) goto L5;
        final boolean r6 = true;
    L6:
        int r8 = R.drawable.img_user_profile_no_album;
        if (r6 == false) goto L9;
        r8 = R.drawable.img_my_user_profile_no_album;
    L9:
        YYLinearLayout r1 = getAddContainer();
        if (r6 == true) goto L13;
        r0 = 8;
    L13:
        r1.setVisibility(r0);
        g.P(getNoAlbumDefaultImage(), r8);
        ViewGroup.LayoutParams r9 = getNoAlbumDefaultImage().getLayoutParams();
        r9.height = getDefaultBgHeight();
        getNoAlbumDefaultImage().setLayoutParams(r9);
        getNoAlbumDefaultImage().setOnClickListener(new com.yy.hiyo.user.profile.adapter.photoview.a(r6, r7));
        return;
    L5:
        r6 = false;
        goto L6
    }
}
