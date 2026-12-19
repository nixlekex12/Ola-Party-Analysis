package com.yy.hiyo.moduleloader.fakeModules.channel;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.channel.cbase.widget.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class ChannelDrawerFakeModuleLoader$FakeChannelDrawerManager$drawer$2 extends Lambda implements Function0<a> {
    public static final ChannelDrawerFakeModuleLoader$FakeChannelDrawerManager$drawer$2 INSTANCE = null;

    public static final class a implements d {

        @NotNull
        private final com.yy.appbase.safelivedata.a<Integer> a;

        a() {
            this.a = new com.yy.appbase.safelivedata.a();
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void Jb() {
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public /* bridge */ /* synthetic */ LiveData P2() {
            return a();
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void Te(@NotNull com.yy.base.callback.a<Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void W1(@NotNull com.yy.base.callback.a<Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void Z3() {
        }

        @NotNull
        public com.yy.appbase.safelivedata.a<Integer> a() {
            return this.a;
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void j5(boolean r1) {
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void z7(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "bannerIds");
        }
    }

    static {
        INSTANCE = new ChannelDrawerFakeModuleLoader$FakeChannelDrawerManager$drawer$2();
    }

    ChannelDrawerFakeModuleLoader$FakeChannelDrawerManager$drawer$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final a invoke() {
        return new a();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ a invoke() {
        return invoke();
    }
}
