package io.objectbox.tree;

import io.objectbox.annotation.apihint.Experimental;

/* JADX INFO: loaded from: classes10.dex */
@Experimental
public class Branch {
    private native long nativeGetBranchId(long r1, long r3, String[] r5);

    private native LeafNode nativeGetLeaf(long r1, long r3, String[] r5);
}
