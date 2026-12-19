package com.yy.appbase.data;

import androidx.annotation.NonNull;
import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class VoiceRoomHistoryDbBean implements b, Comparable<VoiceRoomHistoryDbBean> {

    @Id
    public long id;

    @Index
    String roomId;
    private long timestamp;

    public VoiceRoomHistoryDbBean() {
    }

    public VoiceRoomHistoryDbBean(String r1, long r2) {
        this.roomId = r1;
        this.timestamp = r2;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull VoiceRoomHistoryDbBean r5) {
        if ((getTimestamp() - r5.getTimestamp()) <= 0) goto L5;
        return -1;
    L5:
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull VoiceRoomHistoryDbBean r1) {
        return compareTo2(r1);
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.roomId;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public String getRoomId() {
        return this.roomId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }

    public void setTimestamp(long r1) {
        this.timestamp = r1;
    }
}
