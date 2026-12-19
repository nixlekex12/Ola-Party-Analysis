package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetChannelsByCategoryReq extends AndroidMessage<GetChannelsByCategoryReq, Builder> {
    public static final ProtoAdapter<GetChannelsByCategoryReq> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelsByCategoryReq> CREATOR = null;
    public static final Integer DEFAULT_CAT_ID = null;
    public static final String DEFAULT_INDIE_GAMEID = "";
    public static final Integer DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_RET_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer cat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String indie_gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer ret_num;

    public static final class Builder extends Message.Builder<GetChannelsByCategoryReq, Builder> {
        public int cat_id;
        public String indie_gameid;
        public int offset;
        public int ret_num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelsByCategoryReq build() {
            return new GetChannelsByCategoryReq(Integer.valueOf(this.cat_id), Integer.valueOf(this.offset), Integer.valueOf(this.ret_num), this.indie_gameid, super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder indie_gameid(String r1) {
            this.indie_gameid = r1;
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder ret_num(Integer r1) {
            this.ret_num = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelsByCategoryReq> r0 = ProtoAdapter.newMessageAdapter(GetChannelsByCategoryReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAT_ID = 0;
        DEFAULT_OFFSET = 0;
        DEFAULT_RET_NUM = 0;
    }

    public GetChannelsByCategoryReq(Integer r7, Integer r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetChannelsByCategoryReq(Integer r2, Integer r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cat_id = r2;
        this.offset = r3;
        this.ret_num = r4;
        this.indie_gameid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelsByCategoryReq) == true) goto L8;
        return false;
    L8:
        GetChannelsByCategoryReq r6 = (GetChannelsByCategoryReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L19;
        if (Internal.equals(this.offset, r6.offset) == false) goto L19;
        if (Internal.equals(this.ret_num, r6.ret_num) == false) goto L19;
        if (Internal.equals(this.indie_gameid, r6.indie_gameid) == false) goto L19;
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
        Integer r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.ret_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.indie_gameid;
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
        r0.offset = this.offset.intValue();
        r0.ret_num = this.ret_num.intValue();
        r0.indie_gameid = this.indie_gameid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
