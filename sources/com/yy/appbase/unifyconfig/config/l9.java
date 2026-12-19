package com.yy.appbase.unifyconfig.config;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l9 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final String c = null;

    @Nullable
    private m9 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final CharSequence c(com.yy.appbase.unifyconfig.config.data.d r5, int r6) {
            if (r5 != null) goto L4;
            return null;
        L4:
            if (CommonExtensionsKt.k(r5.b()) == true) goto L6;
            return null;
        L6:
            if (r5.a() == null) goto L12;
            SpannableStringBuilder r0 = new SpannableStringBuilder(r5.b());
            ForegroundColorSpan r1 = new ForegroundColorSpan(r6);
            String r2 = r5.b();
            Intrinsics.e(r2);
            r0.setSpan(r1, 0, r2.length(), 17);
            r5.c(r0);
            return r0;
        L12:
            return null;
        }

        private final CharSequence e(int r4, String r5) {
            if (r5 != null) goto L5;
            return null;
        L5:
            SpannableString r0 = new SpannableString(r5);
            r0.setSpan(new ForegroundColorSpan(r4), 0, r5.length(), 17);
            return r0;
        }

        @NotNull
        public final CharSequence a(int r3) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_PUBLIC_SCREEN_TIPS);
            if ((r0 instanceof l9) == false) goto L20;
            l9 r1 = (l9) r0;
            m9 r2 = l9.a(r1);
            if (r2 == null) goto L7;
            com.yy.appbase.unifyconfig.config.data.d r4 = r2.b();
        L8:
            CharSequence r5 = c(r4, r3);
            if (r5 != null) goto L21;
            m9 r6 = l9.a(r1);
            if (r6 == null) goto L14;
            String r7 = r6.a();
            if (r7 == null) goto L14;
        L15:
            CharSequence r8 = e(r3, r7);
            if (r8 == null) goto L18;
            return r8;
        L18:
            return l9.b();
        L14:
            r7 = l9.b();
            goto L15
        L21:
            return r5;
        L7:
            r4 = null;
            goto L8
        L20:
            return l9.b();
        }

        @NotNull
        public final CharSequence b(int r4) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_PUBLIC_SCREEN_TIPS);
            if ((r0 instanceof l9) == false) goto L18;
            l9 r1 = (l9) r0;
            m9 r2 = l9.a(r1);
            String r3 = null;
            if (r2 == null) goto L7;
            com.yy.appbase.unifyconfig.config.data.d r5 = r2.d();
        L8:
            CharSequence r6 = c(r5, r4);
            if (r6 != null) goto L19;
            m9 r7 = l9.a(r1);
            if (r7 == null) goto L13;
            r3 = r7.c();
        L13:
            CharSequence r8 = e(r4, r3);
            if (r8 == null) goto L16;
            return r8;
        L16:
            return a(r4);
        L19:
            return r6;
        L7:
            r5 = null;
            goto L8
        L18:
            return a(r4);
        }

        @NotNull
        public final CharSequence d(int r4) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_PUBLIC_SCREEN_TIPS);
            if ((r0 instanceof l9) == false) goto L18;
            l9 r1 = (l9) r0;
            m9 r2 = l9.a(r1);
            String r3 = null;
            if (r2 == null) goto L7;
            com.yy.appbase.unifyconfig.config.data.d r5 = r2.f();
        L8:
            CharSequence r6 = c(r5, r4);
            if (r6 != null) goto L19;
            m9 r7 = l9.a(r1);
            if (r7 == null) goto L13;
            r3 = r7.e();
        L13:
            CharSequence r8 = e(r4, r3);
            if (r8 == null) goto L16;
            return r8;
        L16:
            return a(r4);
        L19:
            return r6;
        L7:
            r5 = null;
            goto L8
        L18:
            return a(r4);
        }
    }

    static {
        b = new a(null);
        String r0 = com.yy.base.utils.x0.k(R.string.tips_voice_room_public_screen_tips);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_…_room_public_screen_tips)");
        c = r0;
    }

    public l9() {
    }

    public static final /* synthetic */ m9 a(l9 r0) {
        return r0.a;
    }

    public static final /* synthetic */ String b() {
        return c;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.VOICE_ROOM_PUBLIC_SCREEN_TIPS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "configs");
        com.yy.base.logger.m.o();
        this.a = (m9) com.yy.base.utils.json.a.j(r3, m9.class);     // Catch: Throwable -> L5
        return;
    L5:
        com.yy.base.logger.m.d("VoiceRoomPublicScreenConfig", "parseConfig %s", new Object[]{r3});
    }
}
