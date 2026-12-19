package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class DeleteAccountData {
    private final int entryPage;
    private final boolean showEntry;

    /* JADX WARN: Multi-variable type inference failed */
    public DeleteAccountData() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(false, r0, 3, null);
    }

    public DeleteAccountData(boolean r1, int r2) {
        this.showEntry = r1;
        this.entryPage = r2;
    }

    public /* synthetic */ DeleteAccountData(boolean r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 0;
    L8:
        this(r1, r2);
    }

    public static /* synthetic */ DeleteAccountData copy$default(DeleteAccountData r0, boolean r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.showEntry;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.entryPage;
    L9:
        return r0.copy(r1, r2);
    }

    public final boolean component1() {
        return this.showEntry;
    }

    public final int component2() {
        return this.entryPage;
    }

    @NotNull
    public final DeleteAccountData copy(boolean r2, int r3) {
        return new DeleteAccountData(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeleteAccountData) == true) goto L8;
        return false;
    L8:
        DeleteAccountData r6 = (DeleteAccountData) r5;
        if (this.showEntry == r6.showEntry) goto L12;
        return false;
    L12:
        if (this.entryPage == r6.entryPage) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getEntryPage() {
        return this.entryPage;
    }

    public final boolean getShowEntry() {
        return this.showEntry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean r0 = this.showEntry;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (r1 * 31) + this.entryPage;
    }

    @NotNull
    public String toString() {
        return "DeleteAccountData(showEntry=" + this.showEntry + ", entryPage=" + this.entryPage + ')';
    }
}
