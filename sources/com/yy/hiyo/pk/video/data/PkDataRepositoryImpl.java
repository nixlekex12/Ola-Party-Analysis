package com.yy.hiyo.pk.video.data;

import com.yy.hiyo.pk.video.data.model.h;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class PkDataRepositoryImpl implements a {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    public PkDataRepositoryImpl() {
        this.a = k.b(PkDataRepositoryImpl$mPkConfigModel$2.INSTANCE);
        this.b = k.b(PkDataRepositoryImpl$mPkRelatedModel$2.INSTANCE);
    }

    private final h d() {
        return (h) this.a.getValue();
    }

    private final com.yy.hiyo.pk.video.data.model.j e() {
        return (com.yy.hiyo.pk.video.data.model.j) this.b.getValue();
    }

    @Override // com.yy.hiyo.pk.video.data.a
    public void a() {
        d().a();
        e().a();
    }

    @Override // com.yy.hiyo.pk.video.data.a
    @NotNull
    public h b() {
        return d();
    }

    @Override // com.yy.hiyo.pk.video.data.a
    @NotNull
    public com.yy.hiyo.pk.video.data.model.j c() {
        return e();
    }
}
