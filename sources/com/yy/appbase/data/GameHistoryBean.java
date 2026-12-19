package com.yy.appbase.data;

import androidx.annotation.NonNull;
import com.yy.base.utils.DontProguardClass;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GameHistoryBean implements Cloneable, Comparable<GameHistoryBean> {
    public String gameId;
    public int gameMode;
    public String gameName;
    public long historyBestScore;
    public String iconUrl;
    public int playerCount;
    public int subMode;
    public String tag;
    public int totalCount;
    public int winCount;

    public GameHistoryBean() {
    }

    public Object clone() {
        return (GameHistoryBean) super.clone();
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull GameHistoryBean r2) {
        return r2.totalCount - this.totalCount;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull GameHistoryBean r1) {
        return compareTo2(r1);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L17;
        GameHistoryBean r6 = (GameHistoryBean) r5;
        if (this.gameId.equals(r6.gameId) == true) goto L13;
    L15:
        return false;
    L13:
        if (this.gameName.equals(r6.gameName) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new String[]{this.gameId, this.gameName});
    }
}
