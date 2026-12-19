package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChRecom4DeepLinkReq extends AndroidMessage<ChRecom4DeepLinkReq, Builder> {
    public static final ProtoAdapter<ChRecom4DeepLinkReq> ADAPTER = null;
    public static final Parcelable.Creator<ChRecom4DeepLinkReq> CREATOR = null;
    public static final Integer DEFAULT_CAT_ID = null;
    public static final String DEFAULT_GAMEID = "";
    public static final Integer DEFAULT_SOURCE = null;
    public static final Boolean DEFAULT_USE_RANDOM_MATCH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer cat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean use_random_match;

    public static final class Builder extends Message.Builder<ChRecom4DeepLinkReq, Builder> {
        public int cat_id;
        public String gameid;
        public int source;
        public boolean use_random_match;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChRecom4DeepLinkReq build() {
            return new ChRecom4DeepLinkReq(Integer.valueOf(this.cat_id), Boolean.valueOf(this.use_random_match), Integer.valueOf(this.source), this.gameid, super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder use_random_match(Boolean r1) {
            this.use_random_match = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChRecom4DeepLinkReq> r0 = ProtoAdapter.newMessageAdapter(ChRecom4DeepLinkReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAT_ID = 0;
        DEFAULT_USE_RANDOM_MATCH = Boolean.FALSE;
        DEFAULT_SOURCE = 0;
    }

    public ChRecom4DeepLinkReq(Integer r7, Boolean r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ChRecom4DeepLinkReq(Integer r2, Boolean r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cat_id = r2;
        this.use_random_match = r3;
        this.source = r4;
        this.gameid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChRecom4DeepLinkReq) == true) goto L8;
        return false;
    L8:
        ChRecom4DeepLinkReq r6 = (ChRecom4DeepLinkReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L19;
        if (Internal.equals(this.use_random_match, r6.use_random_match) == false) goto L19;
        if (Internal.equals(this.source, r6.source) == false) goto L19;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.cat_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.use_random_match;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.source;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gameid;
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
        r0.cat_id = this.cat_id.intValue();
        r0.use_random_match = this.use_random_match.booleanValue();
        r0.source = this.source.intValue();
        r0.gameid = this.gameid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
