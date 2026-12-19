package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import biz.UserMark;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BCInfo extends AndroidMessage<BCInfo, Builder> {
    public static final ProtoAdapter<BCInfo> ADAPTER = null;
    public static final Parcelable.Creator<BCInfo> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_FROM_UID = null;
    public static final String DEFAULT_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long from_uid;

    @WireField(adapter = "biz.UserMark#ADAPTER", tag = 5)
    public final UserMark from_umark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "net.ihago.room.api.bigemoji.BCRandomVal#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<BCRandomVal> random_vals;

    public static final class Builder extends Message.Builder<BCInfo, Builder> {
        public String cid;
        public Map<String, String> extra;
        public long from_uid;
        public UserMark from_umark;
        public String id;
        public List<BCRandomVal> random_vals;

        public Builder() {
            this.random_vals = Internal.newMutableList();
            this.extra = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BCInfo build() {
            return new BCInfo(this.id, Long.valueOf(this.from_uid), this.random_vals, this.extra, this.from_umark, this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder extra(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.extra = r1;
            return this;
        }

        public Builder from_uid(Long r3) {
            this.from_uid = r3.longValue();
            return this;
        }

        public Builder from_umark(UserMark r1) {
            this.from_umark = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder random_vals(List<BCRandomVal> r1) {
            Internal.checkElementsNotNull(r1);
            this.random_vals = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BCInfo> r0 = ProtoAdapter.newMessageAdapter(BCInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FROM_UID = 0L;
    }

    public BCInfo(String r9, Long r10, List<BCRandomVal> r11, Map<String, String> r12, UserMark r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public BCInfo(String r2, Long r3, List<BCRandomVal> r4, Map<String, String> r5, UserMark r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.id = r2;
        this.from_uid = r3;
        this.random_vals = Internal.immutableCopyOf("random_vals", r4);
        this.extra = Internal.immutableCopyOf("extra", r5);
        this.from_umark = r6;
        this.cid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BCInfo) == true) goto L8;
        return false;
    L8:
        BCInfo r6 = (BCInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.from_uid, r6.from_uid) == false) goto L23;
        if (this.random_vals.equals(r6.random_vals) == false) goto L23;
        if (this.extra.equals(r6.extra) == false) goto L23;
        if (Internal.equals(this.from_umark, r6.from_umark) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.from_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.random_vals.hashCode()) * 37) + this.extra.hashCode()) * 37;
        UserMark r9 = this.from_umark;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.from_uid = this.from_uid.longValue();
        r0.random_vals = Internal.copyOf(this.random_vals);
        r0.extra = Internal.copyOf(this.extra);
        r0.from_umark = this.from_umark;
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
