package com.yy.hiyo.gamelist.home.adapter.item.listentogether;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.gamelist.home.adapter.item.b<ListenTogetherItemData> {

    @NotNull
    public static final C1892a g = null;

    @NotNull
    private final Function1<ListenTogetherItemData, Unit> f;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.listentogether.a$a, reason: collision with other inner class name */
    public static final class C1892a {
        private C1892a() {
        }

        public /* synthetic */ C1892a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new C1892a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull View r2, @NotNull Function1<? super ListenTogetherItemData, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "onClickAction");
        super(r2);
        this.f = r3;
        com.yy.weight.press.d.c(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        I((ListenTogetherItemData) r1);
    }

    protected void I(@NotNull ListenTogetherItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.f.invoke(r2);
    }
}
