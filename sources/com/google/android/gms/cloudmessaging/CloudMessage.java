package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "CloudMessageCreator")
public final class CloudMessage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CloudMessage> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(id = 1)
    Intent zza;

    @GuardedBy
    private Map<String, String> zzb;

    @Target({ElementType.TYPE_PARAMETER, ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    static {
        CREATOR = new zza();
    }

    @SafeParcelable.Constructor
    public CloudMessage(@NonNull @SafeParcelable.Param(id = 1) Intent r1) {
        this.zza = r1;
    }

    private static int zza(@Nullable String r1) {
        if ("high".equals(r1) == false) goto L7;
        return 1;
    L7:
        if ("normal".equals(r1) == false) goto L10;
        return 2;
    L10:
        return 0;
    }

    @Nullable
    public String getCollapseKey() {
        return this.zza.getStringExtra("collapse_key");
    }

    @NonNull
    public synchronized Map<String, String> getData() {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb != null) goto L23;
        Bundle r0 = this.zza.getExtras();     // Catch: Throwable -> L26
        a r1 = new a();     // Catch: Throwable -> L26
        if (r0 == null) goto L22;
        Iterator<String> r2 = r0.keySet().iterator();     // Catch: Throwable -> L26
    L10:
        if (r2.hasNext() == false) goto L22;
        String r3 = r2.next();     // Catch: Throwable -> L26
        Object r4 = r0.get(r3);     // Catch: Throwable -> L26
        if ((r4 instanceof String) == false) goto L10;
        String r5 = (String) r4;     // Catch: Throwable -> L26
        if (r3.startsWith("google.") == true) goto L10;
        if (r3.equals(RemoteMessageConst.FROM) == true) goto L10;
        if (r3.equals(RemoteMessageConst.MSGTYPE) == true) goto L10;
        if (r3.equals("collapse_key") == true) goto L10;
        r1.put(r3, r5);     // Catch: Throwable -> L26
    L22:
        this.zzb = r1;     // Catch: Throwable -> L26
    L23:
        Map<String, String> r6 = this.zzb;     // Catch: Throwable -> L26
        monitor-exit(this);
        return r6;
    }

    @Nullable
    public String getFrom() {
        return this.zza.getStringExtra(RemoteMessageConst.FROM);
    }

    @NonNull
    public Intent getIntent() {
        return this.zza;
    }

    @Nullable
    public String getMessageId() {
        String r0 = this.zza.getStringExtra("google.message_id");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.zza.getStringExtra("message_id");
    }

    @Nullable
    public String getMessageType() {
        return this.zza.getStringExtra(RemoteMessageConst.MSGTYPE);
    }

    public int getOriginalPriority() {
        String r0 = this.zza.getStringExtra("google.original_priority");
        if (r0 != null) goto L6;
        r0 = this.zza.getStringExtra("google.priority");
    L6:
        return zza(r0);
    }

    public int getPriority() {
        String r0 = this.zza.getStringExtra("google.delivered_priority");
        if (r0 != null) goto L10;
        if ("1".equals(this.zza.getStringExtra("google.priority_reduced")) == false) goto L8;
        return 2;
    L8:
        r0 = this.zza.getStringExtra("google.priority");
    L10:
        return zza(r0);
    }

    @Nullable
    public byte[] getRawData() {
        return this.zza.getByteArrayExtra("rawData");
    }

    @Nullable
    public String getSenderId() {
        return this.zza.getStringExtra("google.c.sender.id");
    }

    public long getSentTime() {
        Bundle r0 = this.zza.getExtras();
        if (r0 == null) goto L5;
        Object r1 = r0.get("google.sent_time");
    L7:
        if ((r1 instanceof Long) == false) goto L11;
        return ((Long) r1).longValue();
    L11:
        if ((r1 instanceof String) == false) goto L19;
        return Long.parseLong((String) r1);
    L14:
        String r2 = String.valueOf(r1);
        StringBuilder r3 = new StringBuilder(r2.length() + 19);
        r3.append("Invalid sent time: ");
        r3.append(r2);
        Log.w("CloudMessage", r3.toString());
        return 0;
    L19:
        return 0;
    L5:
        r1 = null;
        goto L7
    }

    @Nullable
    public String getTo() {
        return this.zza.getStringExtra("google.to");
    }

    public int getTtl() {
        Bundle r0 = this.zza.getExtras();
        if (r0 == null) goto L5;
        Object r1 = r0.get("google.ttl");
    L7:
        if ((r1 instanceof Integer) == false) goto L11;
        return ((Integer) r1).intValue();
    L11:
        if ((r1 instanceof String) == false) goto L19;
        return Integer.parseInt((String) r1);
    L14:
        String r2 = String.valueOf(r1);
        StringBuilder r3 = new StringBuilder(r2.length() + 13);
        r3.append("Invalid TTL: ");
        r3.append(r2);
        Log.w("CloudMessage", r3.toString());
        return 0;
    L19:
        return 0;
    L5:
        r1 = null;
        goto L7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, this.zza, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
