package tv.athena.service.api;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class GroupType {
    private final long groupId;
    private final long groupType;

    public GroupType(long r1, long r3) {
        this.groupType = r1;
        this.groupId = r3;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if ((!Intrinsics.c(GroupType.class, r2)) == false) goto L12;
        return false;
    L12:
        if (r8 == null) goto L21;
        GroupType r9 = (GroupType) r8;
        if (this.groupType == r9.groupType) goto L17;
        return false;
    L17:
        if (this.groupId == r9.groupId) goto L19;
        return false;
    L19:
        return true;
    L21:
        throw new TypeCastException("null cannot be cast to non-null type tv.athena.service.api.GroupType");
    L8:
        r2 = null;
        goto L10
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final long getGroupType() {
        return this.groupType;
    }

    public int hashCode() {
        return (Long.valueOf(this.groupType).hashCode() * 31) + Long.valueOf(this.groupId).hashCode();
    }
}
