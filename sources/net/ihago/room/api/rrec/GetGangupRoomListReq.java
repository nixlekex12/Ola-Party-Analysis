package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGangupRoomListReq extends AndroidMessage<GetGangupRoomListReq, Builder> {
    public static final ProtoAdapter<GetGangupRoomListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGangupRoomListReq> CREATOR = null;
    public static final Integer DEFAULT_GENDER = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final String DEFAULT_SEX = "";
    public static final Long DEFAULT_TAB_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final Map<String, String> convene_filters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    @Deprecated
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    @Deprecated
    public final Long offset;

    @WireField(adapter = "common.Page#ADAPTER", tag = 20)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long tab_id;

    public static final class Builder extends Message.Builder<GetGangupRoomListReq, Builder> {
        public Map<String, String> convene_filters;
        public int gender;
        public List<String> gids;
        public long limit;
        public long offset;
        public Page page;
        public String sex;
        public long tab_id;

        public Builder() {
            this.gids = Internal.newMutableList();
            this.convene_filters = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGangupRoomListReq build() {
            return new GetGangupRoomListReq(Long.valueOf(this.offset), Long.valueOf(this.limit), Integer.valueOf(this.gender), this.gids, this.sex, this.convene_filters, Long.valueOf(this.tab_id), this.page, super.buildUnknownFields());
        }

        public Builder convene_filters(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.convene_filters = r1;
            return this;
        }

        public Builder gender(Integer r1) {
            this.gender = r1.intValue();
            return this;
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        @Deprecated
        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        @Deprecated
        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder sex(String r1) {
            this.sex = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGangupRoomListReq> r0 = ProtoAdapter.newMessageAdapter(GetGangupRoomListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0L;
        DEFAULT_LIMIT = 0L;
        DEFAULT_GENDER = 0;
        DEFAULT_TAB_ID = 0L;
    }

    public GetGangupRoomListReq(Long r11, Long r12, Integer r13, List<String> r14, String r15, Map<String, String> r16, Long r17, Page r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetGangupRoomListReq(Long r2, Long r3, Integer r4, List<String> r5, String r6, Map<String, String> r7, Long r8, Page r9, ByteString r10) {
        super(ADAPTER, r10);
        this.offset = r2;
        this.limit = r3;
        this.gender = r4;
        this.gids = Internal.immutableCopyOf("gids", r5);
        this.sex = r6;
        this.convene_filters = Internal.immutableCopyOf("convene_filters", r7);
        this.tab_id = r8;
        this.page = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGangupRoomListReq) == true) goto L8;
        return false;
    L8:
        GetGangupRoomListReq r6 = (GetGangupRoomListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.offset, r6.offset) == false) goto L27;
        if (Internal.equals(this.limit, r6.limit) == false) goto L27;
        if (Internal.equals(this.gender, r6.gender) == false) goto L27;
        if (this.gids.equals(r6.gids) == false) goto L27;
        if (Internal.equals(this.sex, r6.sex) == false) goto L27;
        if (this.convene_filters.equals(r6.convene_filters) == false) goto L27;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L27;
        if (Internal.equals(this.page, r6.page) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.offset;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.gender;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.gids.hashCode()) * 37;
        String r12 = this.sex;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.convene_filters.hashCode()) * 37;
        Long r15 = this.tab_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Page r18 = this.page;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.offset = this.offset.longValue();
        r0.limit = this.limit.longValue();
        r0.gender = this.gender.intValue();
        r0.gids = Internal.copyOf(this.gids);
        r0.sex = this.sex;
        r0.convene_filters = Internal.copyOf(this.convene_filters);
        r0.tab_id = this.tab_id.longValue();
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
