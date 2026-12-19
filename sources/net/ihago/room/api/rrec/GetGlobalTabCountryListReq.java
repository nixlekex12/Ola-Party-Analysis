package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGlobalTabCountryListReq extends AndroidMessage<GetGlobalTabCountryListReq, Builder> {
    public static final ProtoAdapter<GetGlobalTabCountryListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGlobalTabCountryListReq> CREATOR = null;
    public static final String DEFAULT_CHANNEL = "";
    public static final Long DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_TOP_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String channel;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer top_tab_type;

    public static final class Builder extends Message.Builder<GetGlobalTabCountryListReq, Builder> {
        public String channel;
        public Page page;
        public long tab_id;
        public int top_tab_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGlobalTabCountryListReq build() {
            return new GetGlobalTabCountryListReq(this.page, Integer.valueOf(this.top_tab_type), this.channel, Long.valueOf(this.tab_id), super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder top_tab_type(Integer r1) {
            this.top_tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGlobalTabCountryListReq> r0 = ProtoAdapter.newMessageAdapter(GetGlobalTabCountryListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOP_TAB_TYPE = 0;
        DEFAULT_TAB_ID = 0L;
    }

    public GetGlobalTabCountryListReq(Page r7, Integer r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGlobalTabCountryListReq(Page r2, Integer r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.page = r2;
        this.top_tab_type = r3;
        this.channel = r4;
        this.tab_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGlobalTabCountryListReq) == true) goto L8;
        return false;
    L8:
        GetGlobalTabCountryListReq r6 = (GetGlobalTabCountryListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.top_tab_type, r6.top_tab_type) == false) goto L19;
        if (Internal.equals(this.channel, r6.channel) == false) goto L19;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.top_tab_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.channel;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.tab_id;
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
        r0.page = this.page;
        r0.top_tab_type = this.top_tab_type.intValue();
        r0.channel = this.channel;
        r0.tab_id = this.tab_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
