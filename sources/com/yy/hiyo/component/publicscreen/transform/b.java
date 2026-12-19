package com.yy.hiyo.component.publicscreen.transform;

import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.VoiceMsg;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends d {
    public b() {
    }

    private final void g(VoiceMsg r6) {
        r6.getSections();
        List<MsgSection> r0 = r6.getSections();
        if (r0 != null) goto L5;
        return;
    L5:
        if ((!r0.isEmpty()) == false) goto L26;
        MsgSection r2 = r0.get(0);
        String r3 = null;
        if (r2 == null) goto L9;
        String r4 = r2.getContent();
    L10:
        if (r4 != null) goto L12;
        r4 = "";
    L13:
        MsgSection r1 = r0.get(0);
        if (r1 == null) goto L17;
        r3 = r1.getExtention();
    L17:
        if (p1.G(r3) == false) goto L27;
        long r5 = com.yy.base.utils.json.a.f(r3).optLong("duration");     // Catch: Exception -> L20
        r6.setAudioUrl(r4);     // Catch: Exception -> L20
        r6.setVoiceInfo(new VoiceChatInfo(r4, r5));     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        com.yy.base.logger.m.c("AudioMsgTransform", "ImageMsgTransform !!!", e, new Object[0]);
        return;
    L27:
        return;
    L12:
        Intrinsics.checkNotNullExpressionValue(r4, "it[0]?.content ?: \"\"");
        goto L13
    L9:
        r4 = null;
        goto L10
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        VoiceMsg r3 = new VoiceMsg(r2);
        g(r3);
        return r3;
    }
}
