package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomActsRes extends AndroidMessage<GetRoomActsRes, Builder> {
    public static final ProtoAdapter<GetRoomActsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomActsRes> CREATOR = null;
    public static final Integer DEFAULT_CHANNEL_ROLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<ActDetail> act_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer channel_role;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRoomActsRes, Builder> {
        public List<ActDetail> act_details;
        public int channel_role;
        public Page page;
        public Result result;

        public Builder() {
            this.act_details = Internal.newMutableList();
        }

        public Builder act_details(List<ActDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_details = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomActsRes build() {
            return new GetRoomActsRes(this.result, this.page, this.act_details, Integer.valueOf(this.channel_role), super.buildUnknownFields());
        }

        public Builder channel_role(Integer r1) {
            this.channel_role = r1.intValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomActsRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomActsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHANNEL_ROLE = 0;
    }

    public GetRoomActsRes(Result r7, Page r8, List<ActDetail> r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRoomActsRes(Result r2, Page r3, List<ActDetail> r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.act_details = Internal.immutableCopyOf("act_details", r4);
        this.channel_role = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomActsRes) == true) goto L8;
        return false;
    L8:
        GetRoomActsRes r6 = (GetRoomActsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.act_details.equals(r6.act_details) == false) goto L19;
        if (Internal.equals(this.channel_role, r6.channel_role) == false) goto L19;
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
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.act_details.hashCode()) * 37;
        Integer r9 = this.channel_role;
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
        r0.page = this.page;
        r0.act_details = Internal.copyOf(this.act_details);
        r0.channel_role = this.channel_role.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
