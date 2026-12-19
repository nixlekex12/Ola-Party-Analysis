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
public final class GetEntranceChannelListReq extends AndroidMessage<GetEntranceChannelListReq, Builder> {
    public static final ProtoAdapter<GetEntranceChannelListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceChannelListReq> CREATOR = null;
    public static final String DEFAULT_CHANNEL = "";
    public static final Long DEFAULT_FIRUSETIME = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Boolean DEFAULT_NEED_ENTRANCE_TAB = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 20)
    public final List<Integer> cat_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long firUseTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean need_entrance_tab;

    public static final class Builder extends Message.Builder<GetEntranceChannelListReq, Builder> {
        public List<Integer> cat_ids;
        public String channel;
        public long firUseTime;
        public long limit;
        public boolean need_entrance_tab;

        public Builder() {
            this.cat_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceChannelListReq build() {
            return new GetEntranceChannelListReq(Long.valueOf(this.limit), Long.valueOf(this.firUseTime), this.channel, this.cat_ids, Boolean.valueOf(this.need_entrance_tab), super.buildUnknownFields());
        }

        public Builder cat_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.cat_ids = r1;
            return this;
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder firUseTime(Long r3) {
            this.firUseTime = r3.longValue();
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder need_entrance_tab(Boolean r1) {
            this.need_entrance_tab = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceChannelListReq> r0 = ProtoAdapter.newMessageAdapter(GetEntranceChannelListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0L;
        DEFAULT_FIRUSETIME = 0L;
        DEFAULT_NEED_ENTRANCE_TAB = Boolean.FALSE;
    }

    public GetEntranceChannelListReq(Long r8, Long r9, String r10, List<Integer> r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetEntranceChannelListReq(Long r2, Long r3, String r4, List<Integer> r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.limit = r2;
        this.firUseTime = r3;
        this.channel = r4;
        this.cat_ids = Internal.immutableCopyOf("cat_ids", r5);
        this.need_entrance_tab = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceChannelListReq) == true) goto L8;
        return false;
    L8:
        GetEntranceChannelListReq r6 = (GetEntranceChannelListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.limit, r6.limit) == false) goto L21;
        if (Internal.equals(this.firUseTime, r6.firUseTime) == false) goto L21;
        if (Internal.equals(this.channel, r6.channel) == false) goto L21;
        if (this.cat_ids.equals(r6.cat_ids) == false) goto L21;
        if (Internal.equals(this.need_entrance_tab, r6.need_entrance_tab) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.limit;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.firUseTime;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.channel;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.cat_ids.hashCode()) * 37;
        Boolean r12 = this.need_entrance_tab;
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
        r0.limit = this.limit.longValue();
        r0.firUseTime = this.firUseTime.longValue();
        r0.channel = this.channel;
        r0.cat_ids = Internal.copyOf(this.cat_ids);
        r0.need_entrance_tab = this.need_entrance_tab.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
