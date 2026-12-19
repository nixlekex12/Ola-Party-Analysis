package com.yy.game.moduleloader.fakeloader;

import com.hgrouter.annotation.FakeService;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.callback.k;
import com.yy.hiyo.game.service.s;
import com.yy.hiyo.game.service.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@FakeService
public final class e implements y {

    public static final class a implements s {
        a() {
        }

        @Override // com.yy.hiyo.game.service.s
        public void Hp(@Nullable String r1, @Nullable String r2, long r3, @Nullable k r5) {
        }

        @Override // com.yy.hiyo.game.service.s
        public void Lz(@Nullable GameInfo r1, int r2, @Nullable UserInfoKS r3, long r4, @Nullable k r6, boolean r7) {
        }

        @Override // com.yy.hiyo.game.service.s
        public void Rr(@Nullable k r1) {
        }

        @Override // com.yy.hiyo.game.service.s
        public void fw(@Nullable String r1, @Nullable String r2, long r3, boolean r5, @Nullable k r6) {
        }

        @Override // com.yy.hiyo.game.service.s
        public void nM(@Nullable k r1) {
        }

        @Override // com.yy.hiyo.game.service.s
        public void pc(@Nullable String r1, @Nullable String r2, int r3, long r4) {
        }

        @Override // com.yy.hiyo.game.service.s
        public void y6(@Nullable String r1, int r2, @Nullable String r3, boolean r4, long r5, @Nullable k r7) {
        }
    }

    public e() {
    }

    @Override // com.yy.hiyo.game.service.y
    @NotNull
    public s I0() {
        return new a();
    }
}
