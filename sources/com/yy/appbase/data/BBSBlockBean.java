package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public final class BBSBlockBean implements b {

    @Id
    @JvmField
    public long id;

    @Index
    @NotNull
    private String postId;

    public BBSBlockBean() {
        this.postId = "";
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    @NotNull
    public Object getIndex() {
        return this.postId;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    @NotNull
    public final String getPostId() {
        return this.postId;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setPostId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.postId = r2;
    }
}
