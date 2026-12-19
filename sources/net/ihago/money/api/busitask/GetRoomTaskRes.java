package net.ihago.money.api.busitask;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomTaskRes extends AndroidMessage<GetRoomTaskRes, Builder> {
    public static final ProtoAdapter<GetRoomTaskRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomTaskRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_ROOM_OWNER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean is_room_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Map<Integer, Integer> lv_status;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.busitask.RocketInfo#ADAPTER", tag = 11)
    public final RocketInfo rocket_info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 20)
    public final UserInfo room_owner;

    @WireField(adapter = "net.ihago.money.api.busitask.TaskInfo#ADAPTER", tag = 10)
    public final TaskInfo task_info;

    public static final class Builder extends Message.Builder<GetRoomTaskRes, Builder> {
        public boolean is_room_owner;
        public Map<Integer, Integer> lv_status;
        public Result result;
        public RocketInfo rocket_info;
        public UserInfo room_owner;
        public TaskInfo task_info;

        public Builder() {
            this.lv_status = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomTaskRes build() {
            return new GetRoomTaskRes(this.result, this.task_info, this.rocket_info, this.lv_status, this.room_owner, Boolean.valueOf(this.is_room_owner), super.buildUnknownFields());
        }

        public Builder is_room_owner(Boolean r1) {
            this.is_room_owner = r1.booleanValue();
            return this;
        }

        public Builder lv_status(Map<Integer, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.lv_status = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rocket_info(RocketInfo r1) {
            this.rocket_info = r1;
            return this;
        }

        public Builder room_owner(UserInfo r1) {
            this.room_owner = r1;
            return this;
        }

        public Builder task_info(TaskInfo r1) {
            this.task_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomTaskRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomTaskRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_ROOM_OWNER = Boolean.FALSE;
    }

    public GetRoomTaskRes(Result r9, TaskInfo r10, RocketInfo r11, Map<Integer, Integer> r12, UserInfo r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetRoomTaskRes(Result r2, TaskInfo r3, RocketInfo r4, Map<Integer, Integer> r5, UserInfo r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.task_info = r3;
        this.rocket_info = r4;
        this.lv_status = Internal.immutableCopyOf("lv_status", r5);
        this.room_owner = r6;
        this.is_room_owner = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomTaskRes) == true) goto L8;
        return false;
    L8:
        GetRoomTaskRes r6 = (GetRoomTaskRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.task_info, r6.task_info) == false) goto L23;
        if (Internal.equals(this.rocket_info, r6.rocket_info) == false) goto L23;
        if (this.lv_status.equals(r6.lv_status) == false) goto L23;
        if (Internal.equals(this.room_owner, r6.room_owner) == false) goto L23;
        if (Internal.equals(this.is_room_owner, r6.is_room_owner) == false) goto L23;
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
        TaskInfo r6 = this.task_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RocketInfo r9 = this.rocket_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.lv_status.hashCode()) * 37;
        UserInfo r12 = this.room_owner;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_room_owner;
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
        r0.task_info = this.task_info;
        r0.rocket_info = this.rocket_info;
        r0.lv_status = Internal.copyOf(this.lv_status);
        r0.room_owner = this.room_owner;
        r0.is_room_owner = this.is_room_owner.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
