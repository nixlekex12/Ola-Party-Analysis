package com.facebook.login.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.Profile;
import com.facebook.internal.e0;
import com.facebook.internal.f0;
import com.facebook.internal.g0;
import com.facebook.internal.n0;
import com.live.party.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ProfilePictureView extends FrameLayout {

    @NotNull
    public static final a m = null;

    @NotNull
    private static final String n = null;

    @NotNull
    private final ImageView a;
    private int b;
    private int c;

    @Nullable
    private Bitmap d;

    @Nullable
    private f0 f;

    @Nullable
    private Bitmap g;

    @Nullable
    private com.facebook.f0 h;

    @Nullable
    private String i;
    private boolean j;

    @Nullable
    private b k;
    private int l;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface b {
        void a(@NotNull FacebookException r1);
    }

    @Metadata
    public static final class c extends com.facebook.f0 {
        final /* synthetic */ ProfilePictureView d;

        c(ProfilePictureView r1) {
            this.d = r1;
        }

        @Override // com.facebook.f0
        protected void c(@Nullable Profile r1, @Nullable Profile r2) {
            ProfilePictureView r3 = this.d;
            if (r2 != null) goto L5;
            String r4 = null;
        L6:
            r3.setProfileId(r4);
            ProfilePictureView.b(this.d, true);
            return;
        L5:
            r4 = r2.getId();
            goto L6
        }
    }

    static {
        m = new a(null);
        String r0 = ProfilePictureView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r0, "ProfilePictureView::class.java.simpleName");
        n = r0;
    }

    public ProfilePictureView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.a = new ImageView(getContext());
        this.j = true;
        this.l = -1;
        e();
        g(r3);
    }

    public ProfilePictureView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.a = new ImageView(getContext());
        this.j = true;
        this.l = -1;
        e();
        g(r3);
    }

    public static /* synthetic */ void a(ProfilePictureView r0, g0 r1) {
        k(r0, r1);
    }

    public static final /* synthetic */ void b(ProfilePictureView r0, boolean r1) {
        r0.i(r1);
    }

    private final int c(boolean r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L24;
        return 0;
    L24:
        int r0 = this.l;     // Catch: Throwable -> L21
        if (r0 != (-1)) goto L9;
        if (r5 == true) goto L9;
        return 0;
    L9:
        int r3 = R.dimen.com_facebook_profilepictureview_preset_size_normal;
        if (r0 != (-4)) goto L12;
        r3 = R.dimen.com_facebook_profilepictureview_preset_size_large;
    L19:
        return getResources().getDimensionPixelSize(r3);
    L12:
        if (r0 == (-3)) goto L19;
        if (r0 == (-2)) goto L17;
        if (r0 == (-1)) goto L19;
        return 0;
    L17:
        r3 = R.dimen.com_facebook_profilepictureview_preset_size_small;
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }

    private final Uri d(String r5) {
        Profile r0 = Profile.Companion.b();
        if (r0 == null) goto L8;
        if (AccessToken.Companion.m() == false) goto L8;
        return r0.getProfilePictureUri(this.c, this.b);
    L8:
        return f0.f.a(this.i, this.c, this.b, r5);
    }

    private final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        removeAllViews();     // Catch: Throwable -> L7
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);     // Catch: Throwable -> L7
        this.a.setLayoutParams(r0);     // Catch: Throwable -> L7
        this.a.setScaleType(ImageView.ScaleType.CENTER_INSIDE);     // Catch: Throwable -> L7
        addView(this.a);     // Catch: Throwable -> L7
        this.h = new c(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final boolean f() {
        if (this.c == 0) goto L5;
    L7:
        return false;
    L5:
        if (this.b != 0) goto L7;
        return true;
    }

    private final void g(AttributeSet r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        TypedArray r7 = getContext().obtainStyledAttributes(r6, new int[]{R.attr.com_facebook_is_cropped, R.attr.com_facebook_preset_size});     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r7, "context.obtainStyledAttributes(attrs, R.styleable.com_facebook_profile_picture_view)");     // Catch: Throwable -> L7
        setPresetSize(r7.getInt(1, -1));     // Catch: Throwable -> L7
        setCropped(r7.getBoolean(0, true));     // Catch: Throwable -> L7
        r7.recycle();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void h(g0 r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return;
    L5:
        if (r5 == null) goto L29;
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L7:
        if (Intrinsics.c(r5.c(), this.f) == false) goto L30;
        this.f = null;     // Catch: Throwable -> L21
        Bitmap r0 = r5.a();     // Catch: Throwable -> L21
        Exception r1 = r5.b();     // Catch: Throwable -> L21
        if (r1 == null) goto L15;
        b r6 = this.k;     // Catch: Throwable -> L21
        if (r6 == null) goto L14;
        r6.a(new FacebookException(Intrinsics.o("Error in downloading profile picture for profileId: ", this.i), r1));     // Catch: Throwable -> L21
        return;
    L14:
        n0.e.a(LoggingBehavior.REQUESTS, 6, n, r1.toString());     // Catch: Throwable -> L21
        return;
    L15:
        if (r0 == null) goto L27;
        setImageBitmap(r0);     // Catch: Throwable -> L21
        if (r5.d() == false) goto L28;
        j(false);     // Catch: Throwable -> L21
        return;
    L28:
        return;
    L27:
        return;
    L30:
        return;
    }

    private final void i(boolean r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return;
    L23:
        boolean r0 = m();     // Catch: Throwable -> L20
        String r1 = this.i;     // Catch: Throwable -> L20
        if (r1 != null) goto L8;
    L18:
        l();     // Catch: Throwable -> L20
        return;
    L8:
        if (r1.length() != 0) goto L10;
        boolean r2 = true;
    L11:
        if (r2 == true) goto L18;
        if (f() == true) goto L18;
        if (r0 == true) goto L17;
        if (r4 == true) goto L17;
        return;
    L17:
        j(true);     // Catch: Throwable -> L20
        return;
    L10:
        r2 = false;
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void j(boolean r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L24;
        return;
    L24:
        AccessToken.d r0 = AccessToken.Companion;     // Catch: Throwable -> L21
        String r2 = "";
        if (r0.k() == false) goto L15;
        AccessToken r1 = r0.i();     // Catch: Throwable -> L21
        if (r1 == null) goto L15;
        String r3 = r1.getToken();     // Catch: Throwable -> L21
        if (r3 == null) goto L15;
        r2 = r3;
    L15:
        Uri r4 = d(r2);     // Catch: Throwable -> L21
        Context r6 = getContext();     // Catch: Throwable -> L21
        Intrinsics.checkNotNullExpressionValue(r6, "context");     // Catch: Throwable -> L21
        f0 r7 = new f0.a(r6, r4).b(r5).d(this).c(new g(this)).a();     // Catch: Throwable -> L21
        f0 r8 = this.f;     // Catch: Throwable -> L21
        if (r8 == null) goto L19;
        e0.d(r8);     // Catch: Throwable -> L21
    L19:
        this.f = r7;     // Catch: Throwable -> L21
        e0.f(r7);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void k(ProfilePictureView r1, g0 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h(r2);
    }

    private final void l() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return;
    L23:
        f0 r0 = this.f;     // Catch: Throwable -> L20
        if (r0 == null) goto L9;
        e0.d(r0);     // Catch: Throwable -> L20
    L9:
        Bitmap r1 = this.g;     // Catch: Throwable -> L20
        if (r1 == null) goto L12;
        m();     // Catch: Throwable -> L20
        Bitmap r2 = Bitmap.createScaledBitmap(r1, this.c, this.b, false);     // Catch: Throwable -> L20
    L16:
        setImageBitmap(r2);     // Catch: Throwable -> L20
        return;
    L12:
        if (this.j == false) goto L14;
        int r3 = R.drawable.com_facebook_profile_picture_blank_square;
    L15:
        r2 = BitmapFactory.decodeResource(getResources(), r3);     // Catch: Throwable -> L20
        goto L16
    L14:
        r3 = R.drawable.com_facebook_profile_picture_blank_portrait;
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final boolean m() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L33;
        return false;
    L33:
        int r0 = getHeight();     // Catch: Throwable -> L30
        int r2 = getWidth();     // Catch: Throwable -> L30
        boolean r3 = true;
        if (r2 < 1) goto L29;
        if (r0 < 1) goto L29;
        int r4 = c(false);     // Catch: Throwable -> L30
        if (r4 == 0) goto L12;
        r0 = r4;
        r2 = r0;
    L12:
        if (r2 > r0) goto L18;
        if (this.j == false) goto L16;
        r0 = r2;
    L22:
        if (r2 == this.c) goto L24;
    L27:
        this.c = r2;     // Catch: Throwable -> L30
        this.b = r0;     // Catch: Throwable -> L30
        return r3;
    L24:
        if (r0 != this.b) goto L27;
        r3 = false;
        goto L27
    L16:
        r0 = 0;
        goto L22
    L18:
        if (this.j == false) goto L20;
        r2 = r0;
        goto L22
    L20:
        r2 = 0;
    L29:
        return false;
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final void setImageBitmap(Bitmap r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return;
    L5:
        if (r2 == null) goto L14;
        this.d = r2;     // Catch: Throwable -> L9
        this.a.setImageBitmap(r2);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    }

    @Nullable
    public final b getOnErrorListener() {
        return this.k;
    }

    public final int getPresetSize() {
        return this.l;
    }

    @Nullable
    public final String getProfileId() {
        return this.i;
    }

    public final boolean getShouldUpdateOnProfileChange() {
        com.facebook.f0 r0 = this.h;
        if (r0 != null) goto L6;
        return false;
    L6:
        return r0.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        i(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r9, int r10) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        int r1 = View.MeasureSpec.getSize(r10);
        int r2 = View.MeasureSpec.getSize(r9);
        boolean r5 = true;
        if (View.MeasureSpec.getMode(r10) != 1073741824) goto L5;
    L7:
        boolean r3 = false;
    L9:
        if (View.MeasureSpec.getMode(r9) != 1073741824) goto L11;
    L13:
        r5 = r3;
    L14:
        if (r5 == false) goto L16;
        setMeasuredDimension(r2, r1);
        measureChildren(r9, r10);
        return;
    L16:
        super.onMeasure(r9, r10);
        return;
    L11:
        if (r0.width != (-2)) goto L13;
        r2 = c(true);
        r9 = View.MeasureSpec.makeMeasureSpec(r2, 1073741824);
        goto L14
    L5:
        if (r0.height != (-2)) goto L7;
        r1 = c(true);
        r10 = View.MeasureSpec.makeMeasureSpec(r1, 1073741824);
        r3 = true;
        goto L9
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(@NotNull Parcelable r3) {
        Intrinsics.checkNotNullParameter(r3, "state");
        if (Intrinsics.c(r3.getClass(), Bundle.class) == true) goto L5;
        super.onRestoreInstanceState(r3);
        return;
    L5:
        Bundle r4 = (Bundle) r3;
        super.onRestoreInstanceState(r4.getParcelable("ProfilePictureView_superState"));
        setProfileId(r4.getString("ProfilePictureView_profileId"));
        setPresetSize(r4.getInt("ProfilePictureView_presetSize"));
        setCropped(r4.getBoolean("ProfilePictureView_isCropped"));
        this.c = r4.getInt("ProfilePictureView_width");
        this.b = r4.getInt("ProfilePictureView_height");
        i(true);
    }

    @Override // android.view.View
    @NotNull
    protected Parcelable onSaveInstanceState() {
        Parcelable r0 = super.onSaveInstanceState();
        Bundle r1 = new Bundle();
        r1.putParcelable("ProfilePictureView_superState", r0);
        r1.putString("ProfilePictureView_profileId", this.i);
        r1.putInt("ProfilePictureView_presetSize", this.l);
        r1.putBoolean("ProfilePictureView_isCropped", this.j);
        r1.putInt("ProfilePictureView_width", this.c);
        r1.putInt("ProfilePictureView_height", this.b);
        if (this.f == null) goto L5;
        boolean r2 = true;
    L6:
        r1.putBoolean("ProfilePictureView_refresh", r2);
        return r1;
    L5:
        r2 = false;
        goto L6
    }

    public final void setCropped(boolean r1) {
        this.j = r1;
        i(false);
    }

    public final void setDefaultProfilePicture(@Nullable Bitmap r1) {
        this.g = r1;
    }

    public final void setOnErrorListener(@Nullable b r1) {
        this.k = r1;
    }

    public final void setPresetSize(int r2) {
        if (r2 != (-4)) goto L5;
    L13:
        this.l = r2;
        requestLayout();
        return;
    L5:
        if (r2 == (-3)) goto L13;
        if (r2 == (-2)) goto L13;
        if (r2 == (-1)) goto L13;
        throw new IllegalArgumentException("Must use a predefined preset size");
    }

    public final void setProfileId(@Nullable String r4) {
        String r0 = this.i;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
    L12:
        l();
        r1 = true;
    L13:
        this.i = r4;
        i(r1);
        return;
    L11:
        if (kotlin.text.h.z(this.i, r4, true) == true) goto L13;
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    public final void setShouldUpdateOnProfileChange(boolean r1) {
        if (r1 == false) goto L7;
        com.facebook.f0 r2 = this.h;
        if (r2 == null) goto L13;
        r2.d();
        return;
    L13:
        return;
    L7:
        com.facebook.f0 r3 = this.h;
        if (r3 == null) goto L14;
        r3.e();
        return;
    }
}
