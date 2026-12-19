package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGamePropsConfRes extends AndroidMessage<GetGamePropsConfRes, Builder> {
    public static final ProtoAdapter<GetGamePropsConfRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGamePropsConfRes> CREATOR = null;
    public static final Long DEFAULT_RESULT_MSG_SHOW_DURATION = null;
    public static final Long DEFAULT_SPLASH_INK_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.gamemall.GameProp#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GameProp> props;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public final List<Long> props_show_order;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long result_msg_show_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long splash_ink_id;

    public static final class Builder extends Message.Builder<GetGamePropsConfRes, Builder> {
        public List<GameProp> props;
        public List<Long> props_show_order;
        public Result result;
        public long result_msg_show_duration;
        public long splash_ink_id;

        public Builder() {
            this.props = Internal.newMutableList();
            this.props_show_order = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGamePropsConfRes build() {
            return new GetGamePropsConfRes(this.result, this.props, Long.valueOf(this.result_msg_show_duration), this.props_show_order, Long.valueOf(this.splash_ink_id), super.buildUnknownFields());
        }

        public Builder props(List<GameProp> r1) {
            Internal.checkElementsNotNull(r1);
            this.props = r1;
            return this;
        }

        public Builder props_show_order(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.props_show_order = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder result_msg_show_duration(Long r3) {
            this.result_msg_show_duration = r3.longValue();
            return this;
        }

        public Builder splash_ink_id(Long r3) {
            this.splash_ink_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGamePropsConfRes> r0 = ProtoAdapter.newMessageAdapter(GetGamePropsConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RESULT_MSG_SHOW_DURATION = 0L;
        DEFAULT_SPLASH_INK_ID = 0L;
    }

    public GetGamePropsConfRes(Result r8, List<GameProp> r9, Long r10, List<Long> r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetGamePropsConfRes(Result r2, List<GameProp> r3, Long r4, List<Long> r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.props = Internal.immutableCopyOf("props", r3);
        this.result_msg_show_duration = r4;
        this.props_show_order = Internal.immutableCopyOf("props_show_order", r5);
        this.splash_ink_id = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGamePropsConfRes) == true) goto L8;
        return false;
    L8:
        GetGamePropsConfRes r6 = (GetGamePropsConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.props.equals(r6.props) == false) goto L21;
        if (Internal.equals(this.result_msg_show_duration, r6.result_msg_show_duration) == false) goto L21;
        if (this.props_show_order.equals(r6.props_show_order) == false) goto L21;
        if (Internal.equals(this.splash_ink_id, r6.splash_ink_id) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.props.hashCode()) * 37;
        Long r6 = this.result_msg_show_duration;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.props_show_order.hashCode()) * 37;
        Long r9 = this.splash_ink_id;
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
        r0.result = this.result;
        r0.props = Internal.copyOf(this.props);
        r0.result_msg_show_duration = this.result_msg_show_duration.longValue();
        r0.props_show_order = Internal.copyOf(this.props_show_order);
        r0.splash_ink_id = this.splash_ink_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
