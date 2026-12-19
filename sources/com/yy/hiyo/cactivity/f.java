package com.yy.hiyo.cactivity;

import com.yy.hiyo.cactivity.create.CreateService;
import com.yy.hiyo.cactivity.list.DiscoverListService;
import com.yy.hiyo.cactivity.list.ListService;
import com.yy.hiyo.cactivity.list.TopChannelListService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements com.yy.hiyo.cactivity.base.service.d {

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.e a;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.f b;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.g c;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.g d;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.h f;

    @NotNull
    private final TopChannelListService g;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.c h;

    public f() {
        this.a = new ConfigService();
        this.b = new CreateService();
        this.c = new ListService();
        this.d = new DiscoverListService();
        this.f = new OperateService();
        this.g = new TopChannelListService();
        this.h = new a();
    }

    @Override // com.yy.hiyo.cactivity.base.service.d
    @NotNull
    public com.yy.hiyo.cactivity.base.service.g F3() {
        return this.c;
    }

    @Override // com.yy.hiyo.cactivity.base.service.d
    @NotNull
    public com.yy.hiyo.cactivity.base.service.f Ht() {
        return this.b;
    }

    @Override // com.yy.hiyo.cactivity.base.service.d
    @NotNull
    public com.yy.hiyo.cactivity.base.service.g N7() {
        return this.g;
    }

    @Override // com.yy.hiyo.cactivity.base.service.d
    @NotNull
    public com.yy.hiyo.cactivity.base.service.c O9() {
        return this.h;
    }

    @Override // com.yy.hiyo.cactivity.base.service.d
    @NotNull
    public com.yy.hiyo.cactivity.base.service.e Q() {
        return this.a;
    }

    @Override // com.yy.hiyo.cactivity.base.service.d
    @NotNull
    public com.yy.hiyo.cactivity.base.service.h VG() {
        return this.f;
    }

    @Override // com.yy.hiyo.cactivity.base.service.d
    @NotNull
    public com.yy.hiyo.cactivity.base.service.g kk() {
        return this.d;
    }
}
