package com.yy.voice.officialvoice;

import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.voice.base.offlinevoice.VoiceScene;
import com.yy.hiyo.voice.base.offlinevoice.e;
import com.yy.hiyo.voice.base.offlinevoice.f;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements f {

    @NotNull
    public static final a b = null;

    @NotNull
    private final Map<String, e> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public b() {
        this.a = new LinkedHashMap();
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.f
    public boolean Bk(@NotNull VoiceScene r2) {
        Intrinsics.checkNotNullParameter(r2, UserInfoKS.kvo_scene);
        return true;
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.f
    public void E7(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        e r0 = this.a.remove(r4);
        Object[] r1 = new Object[2];
        boolean r2 = false;
        r1[0] = r4;
        if (r0 != null) goto L5;
        r2 = true;
    L5:
        r1[1] = Boolean.valueOf(r2);
        m.l("VoiceChatService", "destroyHandler roomId: %s, handler == null: %b", r1);
        if (r0 == null) goto L9;
        r0.destroy();
        return;
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.f
    @NotNull
    public e lG(@NotNull String r4, @NotNull com.yy.hiyo.voice.base.offlinevoice.a r5) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        Intrinsics.checkNotNullParameter(r5, "behavior");
        if (TextUtils.isEmpty(r4) == true) goto L18;
        e r0 = this.a.get(r4);
        if (r0 != null) goto L7;
        com.yy.voice.officialvoice.a r1 = new com.yy.voice.officialvoice.a(r4, r5);
        this.a.put(r4, r1);
        return r1;
    L7:
        if (g.f == false) goto L14;
        boolean r6 = d1.g("pageautoswitch", false);
        boolean r2 = d1.g("pageautovoiceswitch", false);
        if (r6 == true) goto L14;
        if (r2 == true) goto L14;
        throw new IllegalArgumentException("obtain duplication handler with roomId " + r4);
    L14:
        return r0;
    L18:
        throw new IllegalArgumentException("roomId can not be empty");
    }
}
