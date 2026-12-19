package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserOptionRes extends AndroidMessage<GetUserOptionRes, Builder> {
    public static final ProtoAdapter<GetUserOptionRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserOptionRes> CREATOR = null;
    public static final Boolean DEFAULT_GANGUP_HOBBYIST = null;
    public static final Boolean DEFAULT_HAVE_ENTER_GANGUP_ROOM = null;
    public static final Boolean DEFAULT_IS_EXPERT = null;
    public static final Boolean DEFAULT_IS_NEW_USER = null;
    public static final Boolean DEFAULT_RECENT_PLAY_GANGUP_30 = null;
    public static final Boolean DEFAULT_SHOW_EDIT_ENTRANCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean gangup_hobbyist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean have_enter_gangup_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_expert;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean recent_play_gangup_30;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean show_edit_entrance;

    public static final class Builder extends Message.Builder<GetUserOptionRes, Builder> {
        public boolean gangup_hobbyist;
        public boolean have_enter_gangup_room;
        public boolean is_expert;
        public boolean is_new_user;
        public boolean recent_play_gangup_30;
        public Result result;
        public boolean show_edit_entrance;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserOptionRes build() {
            return new GetUserOptionRes(this.result, Boolean.valueOf(this.is_expert), Boolean.valueOf(this.is_new_user), Boolean.valueOf(this.show_edit_entrance), Boolean.valueOf(this.have_enter_gangup_room), Boolean.valueOf(this.recent_play_gangup_30), Boolean.valueOf(this.gangup_hobbyist), super.buildUnknownFields());
        }

        public Builder gangup_hobbyist(Boolean r1) {
            this.gangup_hobbyist = r1.booleanValue();
            return this;
        }

        public Builder have_enter_gangup_room(Boolean r1) {
            this.have_enter_gangup_room = r1.booleanValue();
            return this;
        }

        public Builder is_expert(Boolean r1) {
            this.is_expert = r1.booleanValue();
            return this;
        }

        public Builder is_new_user(Boolean r1) {
            this.is_new_user = r1.booleanValue();
            return this;
        }

        public Builder recent_play_gangup_30(Boolean r1) {
            this.recent_play_gangup_30 = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_edit_entrance(Boolean r1) {
            this.show_edit_entrance = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserOptionRes> r0 = ProtoAdapter.newMessageAdapter(GetUserOptionRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_EXPERT = r1;
        DEFAULT_IS_NEW_USER = r1;
        DEFAULT_SHOW_EDIT_ENTRANCE = r1;
        DEFAULT_HAVE_ENTER_GANGUP_ROOM = r1;
        DEFAULT_RECENT_PLAY_GANGUP_30 = r1;
        DEFAULT_GANGUP_HOBBYIST = r1;
    }

    public GetUserOptionRes(Result r10, Boolean r11, Boolean r12, Boolean r13, Boolean r14, Boolean r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetUserOptionRes(Result r2, Boolean r3, Boolean r4, Boolean r5, Boolean r6, Boolean r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.is_expert = r3;
        this.is_new_user = r4;
        this.show_edit_entrance = r5;
        this.have_enter_gangup_room = r6;
        this.recent_play_gangup_30 = r7;
        this.gangup_hobbyist = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserOptionRes) == true) goto L8;
        return false;
    L8:
        GetUserOptionRes r6 = (GetUserOptionRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.is_expert, r6.is_expert) == false) goto L25;
        if (Internal.equals(this.is_new_user, r6.is_new_user) == false) goto L25;
        if (Internal.equals(this.show_edit_entrance, r6.show_edit_entrance) == false) goto L25;
        if (Internal.equals(this.have_enter_gangup_room, r6.have_enter_gangup_room) == false) goto L25;
        if (Internal.equals(this.recent_play_gangup_30, r6.recent_play_gangup_30) == false) goto L25;
        if (Internal.equals(this.gangup_hobbyist, r6.gangup_hobbyist) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_expert;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_new_user;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.show_edit_entrance;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.have_enter_gangup_room;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.recent_play_gangup_30;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.gangup_hobbyist;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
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
        r0.is_expert = this.is_expert.booleanValue();
        r0.is_new_user = this.is_new_user.booleanValue();
        r0.show_edit_entrance = this.show_edit_entrance.booleanValue();
        r0.have_enter_gangup_room = this.have_enter_gangup_room.booleanValue();
        r0.recent_play_gangup_30 = this.recent_play_gangup_30.booleanValue();
        r0.gangup_hobbyist = this.gangup_hobbyist.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
