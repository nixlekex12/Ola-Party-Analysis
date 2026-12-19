package com.yy.appbase.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class TikTokData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final kotlin.j isDeepLinkBigBtn$delegate;

    @KvoFieldAnnotation(name = "isFromDeepLink")
    private boolean isFromDeepLink;

    @KvoFieldAnnotation(name = "user")
    @NotNull
    private TikTikUserInfo user;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public TikTokData() {
        this.user = new TikTikUserInfo("", "", "", 0);
        this.isDeepLinkBigBtn$delegate = kotlin.k.b(AnonymousClass2.INSTANCE);
    }

    @NotNull
    public final TikTikUserInfo getUser() {
        return this.user;
    }

    public final void initFromSettingFlag() {
        setFromDeepLink(d1.g("tt_is_from_deeplink", false));
        String r1 = d1.o("tt_open_id");
        if (r1 != null) goto L5;
        String r3 = "";
    L6:
        String r2 = d1.o("tt_access_token");
        if (r2 != null) goto L9;
        String r4 = "";
    L10:
        String r5 = d1.o("tt_refresh_token");
        if (r5 != null) goto L13;
        String r6 = "";
    L14:
        String r7 = r3;
        String r8 = r4;
        String r9 = r6;
        setUser(new TikTikUserInfo(r7, r8, r9, d1.n("tt_refresh_expires_in", 0)));
        return;
    L13:
        r6 = r5;
        goto L14
    L9:
        r4 = r2;
        goto L10
    L5:
        r3 = r1;
        goto L6
    }

    public final boolean isDeepLinkBigBtn() {
        return ((Boolean) this.isDeepLinkBigBtn$delegate.getValue()).booleanValue();
    }

    public final boolean isFromDeepLink() {
        return this.isFromDeepLink;
    }

    public final void setFromDeepLink(boolean r2) {
        setValue("isFromDeepLink", Boolean.valueOf(r2));
    }

    public final void setUser(@NotNull TikTikUserInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        setValue("user", r3);
        d1.y("tt_open_id", r3.getOpenId());
        d1.y("tt_access_token", r3.getAccessToken());
        d1.y("tt_refresh_token", r3.getRefreshToken());
        d1.x("tt_refresh_expires_in", r3.getRefreshExpiresIn());
    }

    @NotNull
    public String toString() {
        return "TikTokData(isFromDeepLink=" + this.isFromDeepLink + ", user=" + this.user + ", isDeepLinkBigBtn=" + isDeepLinkBigBtn() + ')';
    }
}
