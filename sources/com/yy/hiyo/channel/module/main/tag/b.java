package com.yy.hiyo.channel.module.main.tag;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.s;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.VoiceRoomTagConfigData;
import com.yy.appbase.unifyconfig.config.sd;
import com.yy.hiyo.channel.component.theme.ThemeResManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b {

    @Nullable
    private LinkedHashMap<String, VoiceRoomTagConfigData> a;

    public interface a {
        void a(@Nullable LinkedHashMap<String, VoiceRoomTagConfigData> r1);
    }

    public b() {
    }

    public static /* synthetic */ void a(b r0, a r1, boolean r2, LinkedHashMap r3) {
        f(r0, r1, r2, r3);
    }

    private final LinkedHashMap<String, VoiceRoomTagConfigData> b(LinkedHashMap<String, VoiceRoomTagConfigData> r5) {
        if (r5 == null) goto L12;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        s r1 = (s) r0.U(s.class);
        if (r1.Wx() == false) goto L12;
        LinkedHashMap<String, VoiceRoomTagConfigData> r2 = new LinkedHashMap();
        Iterator<Map.Entry<String, VoiceRoomTagConfigData>> r6 = r5.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        Map.Entry<String, VoiceRoomTagConfigData> r3 = r6.next();
        if (r1.tN(r3.getKey()) == true) goto L7;
        r2.put(r3.getKey(), r3.getValue());
        goto L7
    L11:
        return r2;
    L12:
        return r5;
    }

    private final void c(LinkedHashMap<String, VoiceRoomTagConfigData> r5) {
        if (r5 == null) goto L9;
        Iterator<String> r0 = r5.keySet().iterator();
    L5:
        if (r0.hasNext() == false) goto L15;
        VoiceRoomTagConfigData r1 = r5.get(r0.next());
        if (r1 == null) goto L5;
        ThemeResManager.INSTANCE.setTagThemeMap(r1.getTagId(), r1.getThemeId());
        goto L5
    L15:
        return;
    }

    private final void d(a r2, boolean r3) {
        LinkedHashMap<String, VoiceRoomTagConfigData> r0 = this.a;
        if (r3 == false) goto L5;
        r0 = b(r0);
    L5:
        c(this.a);
        r2.a(r0);
    }

    private static final void f(b r1, a r2, boolean r3, LinkedHashMap r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        r1.a = r4;
        r1.d(r2, r3);
    }

    public final void e(@NotNull final a r3, final boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (this.a != null) goto L10;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_TAGS);
        if (r0 != null) goto L7;
    L9:
        new sd().d(new com.yy.hiyo.channel.module.main.tag.a(this, r3, r4));
        return;
    L7:
        if ((r0 instanceof sd) == false) goto L9;
        this.a = ((sd) r0).e();
    L10:
        d(r3, r4);
    }
}
