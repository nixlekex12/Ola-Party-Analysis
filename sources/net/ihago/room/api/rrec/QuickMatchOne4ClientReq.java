package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QuickMatchOne4ClientReq extends AndroidMessage<QuickMatchOne4ClientReq, Builder> {
    public static final ProtoAdapter<QuickMatchOne4ClientReq> ADAPTER = null;
    public static final Parcelable.Creator<QuickMatchOne4ClientReq> CREATOR = null;
    public static final String DEFAULT_MATCH_GID = "";
    public static final String DEFAULT_SEX = "";
    public static final Integer DEFAULT_SOURCE_ENTRY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final Map<String, String> gangup_filters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String match_gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer source_entry;

    public static final class Builder extends Message.Builder<QuickMatchOne4ClientReq, Builder> {
        public Map<String, String> gangup_filters;
        public String match_gid;
        public String sex;
        public int source_entry;

        public Builder() {
            this.gangup_filters = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QuickMatchOne4ClientReq build() {
            return new QuickMatchOne4ClientReq(this.match_gid, Integer.valueOf(this.source_entry), this.sex, this.gangup_filters, super.buildUnknownFields());
        }

        public Builder gangup_filters(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gangup_filters = r1;
            return this;
        }

        public Builder match_gid(String r1) {
            this.match_gid = r1;
            return this;
        }

        public Builder sex(String r1) {
            this.sex = r1;
            return this;
        }

        public Builder source_entry(Integer r1) {
            this.source_entry = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<QuickMatchOne4ClientReq> r0 = ProtoAdapter.newMessageAdapter(QuickMatchOne4ClientReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE_ENTRY = 0;
    }

    public QuickMatchOne4ClientReq(String r7, Integer r8, String r9, Map<String, String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public QuickMatchOne4ClientReq(String r2, Integer r3, String r4, Map<String, String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.match_gid = r2;
        this.source_entry = r3;
        this.sex = r4;
        this.gangup_filters = Internal.immutableCopyOf("gangup_filters", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QuickMatchOne4ClientReq) == true) goto L8;
        return false;
    L8:
        QuickMatchOne4ClientReq r6 = (QuickMatchOne4ClientReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.match_gid, r6.match_gid) == false) goto L19;
        if (Internal.equals(this.source_entry, r6.source_entry) == false) goto L19;
        if (Internal.equals(this.sex, r6.sex) == false) goto L19;
        if (this.gangup_filters.equals(r6.gangup_filters) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        String r9 = this.sex;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.gangup_filters.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.sex = this.sex;
        r0.gangup_filters = Internal.copyOf(this.gangup_filters);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
