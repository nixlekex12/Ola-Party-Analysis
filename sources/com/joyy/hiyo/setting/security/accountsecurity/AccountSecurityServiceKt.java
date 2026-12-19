package com.joyy.hiyo.setting.security.accountsecurity;

import android.graphics.drawable.Drawable;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.security.setting.AccountSecurityData;
import com.yy.hiyo.login.security.setting.BindItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.thirdpartyuserprofile.ThirdpartyUserInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class AccountSecurityServiceKt {

    @NotNull
    private static final List<LoginTypeData> a = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTypeData.values().length];
            r0[LoginTypeData.PHONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[LoginTypeData.FACEBOOK.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[LoginTypeData.GOOGLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[LoginTypeData.TIKTOK.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[LoginTypeData.ZALO.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[LoginTypeData.LINE.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[LoginTypeData.SNAPCHAT.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        final /* synthetic */ Integer[] a;

        public b(Integer[] r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r2, T r3) {
            return kotlin.comparisons.a.d(Integer.valueOf(kotlin.collections.j.Q(this.a, Integer.valueOf(((BindItem) r2).getType().getType()))), Integer.valueOf(kotlin.collections.j.Q(this.a, Integer.valueOf(((BindItem) r3).getType().getType()))));
        }
    }

    static {
        a = kotlin.collections.r.p(new LoginTypeData[]{LoginTypeData.PHONE, LoginTypeData.FACEBOOK, LoginTypeData.GOOGLE, LoginTypeData.TIKTOK});
    }

    public static final /* synthetic */ BindItem a(AccountSecurityData r0, LoginTypeData r1) {
        return e(r0, r1);
    }

    public static final /* synthetic */ List b() {
        return a;
    }

    public static final /* synthetic */ String c(List r0) {
        return j(r0);
    }

    public static final /* synthetic */ List d(List r0) {
        return k(r0);
    }

    private static final BindItem e(AccountSecurityData r2, LoginTypeData r3) {
        Iterator<T> r4 = r2.getBindList().iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        Object r0 = r4.next();
        if (((BindItem) r0).getType() != r3) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L4;
    L13:
        return (BindItem) r0;
    L8:
        r1 = false;
        goto L9
    L11:
        r0 = null;
        goto L13
    }

    @NotNull
    public static final Drawable f(@NotNull LoginTypeData r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        switch(a.a[r1.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        int r2 = R.drawable.ico_hago;
    L12:
        Drawable r3 = x0.e(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "getDrawable(\n    when (t…drawable.ico_hago\n    }\n)");
        return r3;
    L5:
        r2 = R.drawable.login_snapchat;
        goto L12
    L6:
        r2 = R.drawable.login_line;
        goto L12
    L7:
        r2 = R.drawable.login_zalo;
        goto L12
    L8:
        r2 = R.drawable.safe_icon_tiktok;
        goto L12
    L9:
        r2 = R.drawable.safe_icon_google;
        goto L12
    L10:
        r2 = R.drawable.safe_icon_facebook;
        goto L12
    L11:
        r2 = R.drawable.safe_icon_mobilephone;
        goto L12
    }

    @NotNull
    public static final String g(@NotNull LoginTypeData r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        String r0 = "";
        switch(a.a[r1.ordinal()]) {
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L12;
        };
    L5:
        r0 = x0.k(R.string.snapchat_sdk_appid);
        String r2 = "getString(R.string.snapchat_sdk_appid)";
    L11:
        Intrinsics.checkNotNullExpressionValue(r0, r2);
        goto L12
    L6:
        r0 = x0.k(R.string.line_channel_id);
        r2 = "getString(R.string.line_channel_id)";
        goto L11
    L7:
        r0 = x0.k(R.string.com_zalo_sdk_appId);
        r2 = "getString(R.string.com_zalo_sdk_appId)";
        goto L11
    L8:
        r0 = x0.k(R.string.tiktok_client_key);
        r2 = "getString(R.string.tiktok_client_key)";
        goto L11
    L9:
        r0 = x0.k(R.string.google_login_app_id);
        r2 = "getString(R.string.google_login_app_id)";
        goto L11
    L10:
        r0 = x0.k(R.string.facebook_app_id);
        r2 = "getString(R.string.facebook_app_id)";
    L12:
        return r0;
    }

    public static final int h(@NotNull LoginTypeData r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        switch(a.a[r1.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        return -1;
    L5:
        return 14;
    L6:
        return 7;
    L7:
        return 9;
    L8:
        return 31;
    L9:
        return 6;
    L10:
        return 5;
    L11:
        return 21;
    }

    public static final String i(@NotNull LoginTypeData r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        switch(a.a[r1.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        int r2 = R.string.unknown;
    L13:
        return x0.k(r2);
    L5:
        r2 = R.string.share_platform_snapchat;
        goto L13
    L6:
        r2 = R.string.share_platform_line;
        goto L13
    L7:
        r2 = R.string.share_platform_zalo;
        goto L13
    L8:
        r2 = R.string.login_tiktok;
        goto L13
    L9:
        r2 = R.string.login_google_btn;
        goto L13
    L10:
        r2 = R.string.fb;
        goto L13
    L11:
        r2 = R.string.login_mobile_phone;
        goto L13
    }

    private static final String j(List<ThirdpartyUserInfo> r9) {
        return kotlin.collections.r.r0(r9, null, null, null, 0, null, AccountSecurityServiceKt$hgString$1.INSTANCE, 31, null);
    }

    private static final List<BindItem> k(List<BindItem> r5) {
        Integer[] r1 = {1, 3, 13};
        ArrayList r0 = new ArrayList();
        Iterator<T> r2 = r5.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (kotlin.collections.j.B(r1, Integer.valueOf(((BindItem) r3).getType().getType())) == false) goto L4;
        r0.add(r3);
        goto L4
    L8:
        List r4 = kotlin.collections.r.J0(r0, new b(r1));
        return kotlin.collections.r.A0(r4, kotlin.collections.r.y0(r5, r4));
    }
}
