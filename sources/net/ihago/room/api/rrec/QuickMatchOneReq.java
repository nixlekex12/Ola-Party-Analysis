package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QuickMatchOneReq extends AndroidMessage<QuickMatchOneReq, Builder> {
    public static final ProtoAdapter<QuickMatchOneReq> ADAPTER = null;
    public static final Parcelable.Creator<QuickMatchOneReq> CREATOR = null;
    public static final Boolean DEFAULT_BEEN_KTV = null;
    public static final Boolean DEFAULT_CTYPE = null;
    public static final String DEFAULT_MATCH_GID = "";
    public static final Integer DEFAULT_SOURCE_ENTRY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean been_ktv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean ctype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> match_gameids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String match_gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer source_entry;

    public static final class Builder extends Message.Builder<QuickMatchOneReq, Builder> {
        public boolean been_ktv;
        public boolean ctype;
        public List<String> match_gameids;
        public String match_gid;
        public int source_entry;

        public Builder() {
            this.match_gameids = Internal.newMutableList();
        }

        public Builder been_ktv(Boolean r1) {
            this.been_ktv = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QuickMatchOneReq build() {
            return new QuickMatchOneReq(this.match_gid, Integer.valueOf(this.source_entry), Boolean.valueOf(this.been_ktv), Boolean.valueOf(this.ctype), this.match_gameids, super.buildUnknownFields());
        }

        public Builder ctype(Boolean r1) {
            this.ctype = r1.booleanValue();
            return this;
        }

        public Builder match_gameids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.match_gameids = r1;
            return this;
        }

        public Builder match_gid(String r1) {
            this.match_gid = r1;
            return this;
        }

        public Builder source_entry(Integer r1) {
            this.source_entry = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<QuickMatchOneReq> r0 = ProtoAdapter.newMessageAdapter(QuickMatchOneReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE_ENTRY = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_BEEN_KTV = r1;
        DEFAULT_CTYPE = r1;
    }

    public QuickMatchOneReq(String r8, Integer r9, Boolean r10, Boolean r11, List<String> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public QuickMatchOneReq(String r2, Integer r3, Boolean r4, Boolean r5, List<String> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.match_gid = r2;
        this.source_entry = r3;
        this.been_ktv = r4;
        this.ctype = r5;
        this.match_gameids = Internal.immutableCopyOf("match_gameids", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QuickMatchOneReq) == true) goto L8;
        return false;
    L8:
        QuickMatchOneReq r6 = (QuickMatchOneReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.match_gid, r6.match_gid) == false) goto L21;
        if (Internal.equals(this.source_entry, r6.source_entry) == false) goto L21;
        if (Internal.equals(this.been_ktv, r6.been_ktv) == false) goto L21;
        if (Internal.equals(this.ctype, r6.ctype) == false) goto L21;
        if (this.match_gameids.equals(r6.match_gameids) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.match_gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.source_entry;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.been_ktv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.ctype;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.match_gameids.hashCode();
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
        r0.match_gid = this.match_gid;
        r0.source_entry = this.source_entry.intValue();
        r0.been_ktv = this.been_ktv.booleanValue();
        r0.ctype = this.ctype.booleanValue();
        r0.match_gameids = Internal.copyOf(this.match_gameids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
