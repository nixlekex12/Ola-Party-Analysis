package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetRoomLatestActsReq extends AndroidMessage<BatchGetRoomLatestActsReq, Builder> {
    public static final ProtoAdapter<BatchGetRoomLatestActsReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetRoomLatestActsReq> CREATOR = null;
    public static final Long DEFAULT_RECENT_START = null;
    public static final Boolean DEFAULT_RET_USER_BOOKED = null;
    public static final String DEFAULT_THEME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long recent_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ret_user_booked;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String theme_id;

    public static final class Builder extends Message.Builder<BatchGetRoomLatestActsReq, Builder> {
        public List<String> cids;
        public long recent_start;
        public boolean ret_user_booked;
        public String theme_id;

        public Builder() {
            this.cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetRoomLatestActsReq build() {
            return new BatchGetRoomLatestActsReq(this.cids, Long.valueOf(this.recent_start), Boolean.valueOf(this.ret_user_booked), this.theme_id, super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder recent_start(Long r3) {
            this.recent_start = r3.longValue();
            return this;
        }

        public Builder ret_user_booked(Boolean r1) {
            this.ret_user_booked = r1.booleanValue();
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetRoomLatestActsReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetRoomLatestActsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RECENT_START = 0L;
        DEFAULT_RET_USER_BOOKED = Boolean.FALSE;
    }

    public BatchGetRoomLatestActsReq(List<String> r7, Long r8, Boolean r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BatchGetRoomLatestActsReq(List<String> r2, Long r3, Boolean r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cids = Internal.immutableCopyOf("cids", r2);
        this.recent_start = r3;
        this.ret_user_booked = r4;
        this.theme_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetRoomLatestActsReq) == true) goto L8;
        return false;
    L8:
        BatchGetRoomLatestActsReq r6 = (BatchGetRoomLatestActsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.cids.equals(r6.cids) == false) goto L19;
        if (Internal.equals(this.recent_start, r6.recent_start) == false) goto L19;
        if (Internal.equals(this.ret_user_booked, r6.ret_user_booked) == false) goto L19;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.cids.hashCode()) * 37;
        Long r2 = this.recent_start;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.ret_user_booked;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.theme_id;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.cids = Internal.copyOf(this.cids);
        r0.recent_start = this.recent_start.longValue();
        r0.ret_user_booked = this.ret_user_booked.booleanValue();
        r0.theme_id = this.theme_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
