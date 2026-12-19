package com.yy.base.sword;

import com.inmobi.commons.core.configs.CrashConfig;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements com.duowan.sword.plugin.file.storage.cleaner.e {

    @NotNull
    public static final C0821a a = null;

    /* JADX INFO: renamed from: com.yy.base.sword.a$a, reason: collision with other inner class name */
    public static final class C0821a {
        private C0821a() {
        }

        public /* synthetic */ C0821a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C0821a(null);
    }

    public a() {
    }

    private final void b(Map<String, com.duowan.sword.plugin.file.storage.cleaner.a> r3, String r4, String r5, long r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r4);
        String r7 = File.separator;
        r0.append(r7);
        r0.append("persist");
        r0.append(r7);
        r0.append(r5);
        r3.put(r0.toString(), new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(7).d(r6).a());
    }

    @Override // com.duowan.sword.plugin.file.storage.cleaner.e
    @NotNull
    public Map<String, com.duowan.sword.plugin.file.storage.cleaner.a> a() {
        LinkedHashMap r6 = new LinkedHashMap();
        String r7 = com.yy.base.utils.filestorage.b.l().j();
        String r8 = com.yy.base.utils.filestorage.b.l().h();
        String r9 = com.yy.base.utils.filestorage.b.l().p();
        String r10 = com.yy.base.utils.filestorage.b.l().n();
        File r0 = com.yy.base.utils.filestorage.b.l().u();
        if (r0 == null) goto L6;
        String r1 = r0.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r1, "it.absolutePath");
        r6.put(r1, new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(1).d(104857600).e(CrashConfig.DEFAULT_MAX_NO_OF_LINES).b(true).f(false).a());
    L6:
        if (r8 == null) goto L8;
        StringBuilder r2 = new StringBuilder();
        r2.append(r8);
        String r4 = File.separator;
        r2.append(r4);
        r2.append("music");
        r6.put(r2.toString(), new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(1).d(209715200).a());
        b(r6, r8, "gift_res_svga", 209715200);
        b(r6, r8, "gift_video", 104857600);
        b(r6, r8, "ar_gift", 52428800);
        b(r6, r8, "plash_res", 52428800);
        b(r6, r8, "home_ad_res", 52428800);
        b(r6, r8, "chat_theme_video", 52428800);
        b(r6, r8, "props_3d_url", 52428800);
        r6.put(r8 + r4 + "UnityAdsCache", new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(2).d(104857600).a());
    L8:
        if (r7 == null) goto L11;
        StringBuilder r3 = new StringBuilder();
        r3.append(r7);
        String r5 = File.separator;
        r3.append(r5);
        r3.append("ktv");
        r3.append(r5);
        r3.append("instrumental");
        r6.put(r3.toString(), new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(2).d(104857600).a());
        r6.put(r7 + r5 + "ktv" + r5 + "lyric", new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(2).e(100).a());
        StringBuilder r11 = new StringBuilder();
        r11.append(r7);
        r11.append(r5);
        r11.append("bbs_crop");
        r6.put(r11.toString(), new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(1).d(10485760).a());
        r6.put(r7 + r5 + "ktv" + r5 + "recordAudio", new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(2).d(104857600).a());
    L11:
        if (r9 == null) goto L13;
        StringBuilder r12 = new StringBuilder();
        r12.append(r9);
        String r13 = File.separator;
        r12.append(r13);
        r12.append("micUp");
        r12.append(r13);
        r12.append("preSong");
        r6.put(r12.toString(), new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(2).d(104857600).a());
        r6.put(r9 + r13 + "storage", new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(1).d(104857600).f(false).a());
        r6.put(r9 + r13 + "log", new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(7).d(20971520).a());
        r6.put(r9 + r13 + "dress", new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(7).d(104857600).a());
    L13:
        if (r10 == null) goto L15;
        StringBuilder r14 = new StringBuilder();
        r14.append(r10);
        String r15 = File.separator;
        r14.append(r15);
        r14.append("video-player");
        r6.put(r14.toString(), new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(7).d(52428800).a());
        r6.put(r10 + r15 + "svga-gift", new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(7).d(52428800).a());
        r6.put(r10 + r15 + "video", new com.duowan.sword.plugin.file.storage.cleaner.a.C0300a().c(1).d(52428800).f(false).a());
    L15:
        return r6;
    }
}
