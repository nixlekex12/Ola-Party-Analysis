package com.yy.hiyo.channel.component.setting.data;

import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements IGroupItem<String> {

    @NotNull
    private final String a;
    private long b;

    public e(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "avatarUrl");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public /* bridge */ /* synthetic */ String a() {
        return b();
    }

    @NotNull
    public String b() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public int type() {
        return 7;
    }
}
