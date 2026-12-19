package androidx.room;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class q0 {
    public static String a(String r2) {
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + r2 + "')";
    }
}
