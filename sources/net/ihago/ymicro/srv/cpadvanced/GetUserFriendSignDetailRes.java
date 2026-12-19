package net.ihago.ymicro.srv.cpadvanced;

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
public final class GetUserFriendSignDetailRes extends AndroidMessage<GetUserFriendSignDetailRes, Builder> {
    public static final ProtoAdapter<GetUserFriendSignDetailRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserFriendSignDetailRes> CREATOR = null;
    public static final Integer DEFAULT_ALREADY_LIGHT_UP = null;
    public static final Integer DEFAULT_CURRENT_WEAR_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer already_light_up;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer current_wear_type;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.ymicro.srv.cpadvanced.SignTaskDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<SignTaskDetail> sign_task_task_details;

    public static final class Builder extends Message.Builder<GetUserFriendSignDetailRes, Builder> {
        public int already_light_up;
        public int current_wear_type;
        public Result result;
        public List<SignTaskDetail> sign_task_task_details;

        public Builder() {
            this.sign_task_task_details = Internal.newMutableList();
        }

        public Builder already_light_up(Integer r1) {
            this.already_light_up = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserFriendSignDetailRes build() {
            return new GetUserFriendSignDetailRes(this.result, Integer.valueOf(this.already_light_up), this.sign_task_task_details, Integer.valueOf(this.current_wear_type), super.buildUnknownFields());
        }

        public Builder current_wear_type(Integer r1) {
            this.current_wear_type = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sign_task_task_details(List<SignTaskDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.sign_task_task_details = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserFriendSignDetailRes> r0 = ProtoAdapter.newMessageAdapter(GetUserFriendSignDetailRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALREADY_LIGHT_UP = 0;
        DEFAULT_CURRENT_WEAR_TYPE = 0;
    }

    public GetUserFriendSignDetailRes(Result r7, Integer r8, List<SignTaskDetail> r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserFriendSignDetailRes(Result r2, Integer r3, List<SignTaskDetail> r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.already_light_up = r3;
        this.sign_task_task_details = Internal.immutableCopyOf("sign_task_task_details", r4);
        this.current_wear_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserFriendSignDetailRes) == true) goto L8;
        return false;
    L8:
        GetUserFriendSignDetailRes r6 = (GetUserFriendSignDetailRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.already_light_up, r6.already_light_up) == false) goto L19;
        if (this.sign_task_task_details.equals(r6.sign_task_task_details) == false) goto L19;
        if (Internal.equals(this.current_wear_type, r6.current_wear_type) == false) goto L19;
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
        Integer r6 = this.already_light_up;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.sign_task_task_details.hashCode()) * 37;
        Integer r9 = this.current_wear_type;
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
        r0.already_light_up = this.already_light_up.intValue();
        r0.sign_task_task_details = Internal.copyOf(this.sign_task_task_details);
        r0.current_wear_type = this.current_wear_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
