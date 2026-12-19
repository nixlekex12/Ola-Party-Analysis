package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_QUEUE_WHITE_ROOM = null;
    public static final Long DEFAULT_JUMP_QUEUE_LEAST_DIAMOND = null;
    public static final Long DEFAULT_VIP_DIAMOND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CPDiamond#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final CPDiamond cp_diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 41)
    public final List<Long> host_gift_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_queue_white_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long jump_queue_least_diamond;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CPShowConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<CPShowConfig> show_configs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 51)
    public final Long vip_diamond;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public CPDiamond cp_diamond;
        public List<Long> host_gift_ids;
        public boolean is_queue_white_room;
        public long jump_queue_least_diamond;
        public Result result;
        public List<CPShowConfig> show_configs;
        public long vip_diamond;

        public Builder() {
            this.show_configs = Internal.newMutableList();
            this.host_gift_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, Boolean.valueOf(this.is_queue_white_room), Long.valueOf(this.jump_queue_least_diamond), this.show_configs, this.cp_diamond, this.host_gift_ids, Long.valueOf(this.vip_diamond), super.buildUnknownFields());
        }

        public Builder cp_diamond(CPDiamond r1) {
            this.cp_diamond = r1;
            return this;
        }

        public Builder host_gift_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.host_gift_ids = r1;
            return this;
        }

        public Builder is_queue_white_room(Boolean r1) {
            this.is_queue_white_room = r1.booleanValue();
            return this;
        }

        public Builder jump_queue_least_diamond(Long r3) {
            this.jump_queue_least_diamond = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_configs(List<CPShowConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.show_configs = r1;
            return this;
        }

        public Builder vip_diamond(Long r3) {
            this.vip_diamond = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_QUEUE_WHITE_ROOM = Boolean.FALSE;
        DEFAULT_JUMP_QUEUE_LEAST_DIAMOND = 0L;
        DEFAULT_VIP_DIAMOND = 0L;
    }

    public GetConfigRes(Result r10, Boolean r11, Long r12, List<CPShowConfig> r13, CPDiamond r14, List<Long> r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, Boolean r3, Long r4, List<CPShowConfig> r5, CPDiamond r6, List<Long> r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.is_queue_white_room = r3;
        this.jump_queue_least_diamond = r4;
        this.show_configs = Internal.immutableCopyOf("show_configs", r5);
        this.cp_diamond = r6;
        this.host_gift_ids = Internal.immutableCopyOf("host_gift_ids", r7);
        this.vip_diamond = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.is_queue_white_room, r6.is_queue_white_room) == false) goto L25;
        if (Internal.equals(this.jump_queue_least_diamond, r6.jump_queue_least_diamond) == false) goto L25;
        if (this.show_configs.equals(r6.show_configs) == false) goto L25;
        if (Internal.equals(this.cp_diamond, r6.cp_diamond) == false) goto L25;
        if (this.host_gift_ids.equals(r6.host_gift_ids) == false) goto L25;
        if (Internal.equals(this.vip_diamond, r6.vip_diamond) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_queue_white_room;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.jump_queue_least_diamond;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.show_configs.hashCode()) * 37;
        CPDiamond r12 = this.cp_diamond;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.host_gift_ids.hashCode()) * 37;
        Long r15 = this.vip_diamond;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.is_queue_white_room = this.is_queue_white_room.booleanValue();
        r0.jump_queue_least_diamond = this.jump_queue_least_diamond.longValue();
        r0.show_configs = Internal.copyOf(this.show_configs);
        r0.cp_diamond = this.cp_diamond;
        r0.host_gift_ids = Internal.copyOf(this.host_gift_ids);
        r0.vip_diamond = this.vip_diamond.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
