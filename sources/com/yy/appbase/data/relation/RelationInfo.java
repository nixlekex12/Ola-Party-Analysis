package com.yy.appbase.data.relation;

import com.yy.appbase.data.b;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Convert;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public final class RelationInfo extends e implements b {

    @NotNull
    public static final a Companion = null;

    @Id
    @JvmField
    public long id;

    @KvoFieldAnnotation(name = "path")
    private int path;

    @KvoFieldAnnotation(name = "relation")
    @Convert
    @NotNull
    private Relation relation;

    @Index
    private long uid;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public RelationInfo() {
        this.relation = Relation.NONE;
        this.path = 100;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return com.yy.appbase.data.a.a(this);
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    @NotNull
    public Object getIndex() {
        return Long.valueOf(this.uid);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return com.yy.appbase.data.a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return com.yy.appbase.data.a.c(this);
    }

    public final int getPath() {
        return this.path;
    }

    @NotNull
    public final Relation getRelation() {
        return this.relation;
    }

    public final long getUid() {
        return this.uid;
    }

    public final boolean isFan() {
        Relation r0 = this.relation;
        if (r0 != Relation.FAN) goto L5;
    L8:
        return true;
    L5:
        if (r0 == Relation.FRIEND) goto L8;
        return false;
    }

    public final boolean isFollow() {
        Relation r0 = this.relation;
        if (r0 != Relation.FOLLOW) goto L5;
    L8:
        return true;
    L5:
        if (r0 == Relation.FRIEND) goto L8;
        return false;
    }

    public final boolean isFriend() {
        if (this.relation != Relation.FRIEND) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setPath(int r1) {
        this.path = r1;
    }

    public final void setRelation(@NotNull Relation r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("relation", r2);
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }

    @NotNull
    public String toString() {
        return "RelationInfo(uid=" + this.uid + ", relation=" + this.relation + ", path='" + this.path + "')";
    }
}
