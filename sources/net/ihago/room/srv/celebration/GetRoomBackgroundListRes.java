package net.ihago.room.srv.celebration;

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
public final class GetRoomBackgroundListRes extends AndroidMessage<GetRoomBackgroundListRes, Builder> {
    public static final ProtoAdapter<GetRoomBackgroundListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomBackgroundListRes> CREATOR = null;
    public static final Integer DEFAULT_CURRENT_BG_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.celebration.BasicLayoutURL#ADAPTER", tag = 21)
    public final BasicLayoutURL basic_layout_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer current_bg_type;

    @WireField(adapter = "net.ihago.room.srv.celebration.CustomizedBackgroundInfo#ADAPTER", tag = 12)
    public final CustomizedBackgroundInfo customized_upload_bg_list;

    @WireField(adapter = "net.ihago.room.srv.celebration.CustomizeWordContent#ADAPTER", tag = 13)
    public final CustomizeWordContent customized_word_content;

    @WireField(adapter = "net.ihago.room.srv.celebration.PreSetBackgroundInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PreSetBackgroundInfo> pre_set_bg_list;

    @WireField(adapter = "net.ihago.room.srv.celebration.RoomPrivilege#ADAPTER", tag = 10)
    public final RoomPrivilege privilege;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.srv.celebration.TextColor#ADAPTER", tag = 14)
    public final TextColor text_color;

    public static final class Builder extends Message.Builder<GetRoomBackgroundListRes, Builder> {
        public BasicLayoutURL basic_layout_url;
        public int current_bg_type;
        public CustomizedBackgroundInfo customized_upload_bg_list;
        public CustomizeWordContent customized_word_content;
        public List<PreSetBackgroundInfo> pre_set_bg_list;
        public RoomPrivilege privilege;
        public Result result;
        public TextColor text_color;

        public Builder() {
            this.pre_set_bg_list = Internal.newMutableList();
        }

        public Builder basic_layout_url(BasicLayoutURL r1) {
            this.basic_layout_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomBackgroundListRes build() {
            return new GetRoomBackgroundListRes(this.result, Integer.valueOf(this.current_bg_type), this.privilege, this.pre_set_bg_list, this.customized_upload_bg_list, this.customized_word_content, this.text_color, this.basic_layout_url, super.buildUnknownFields());
        }

        public Builder current_bg_type(Integer r1) {
            this.current_bg_type = r1.intValue();
            return this;
        }

        public Builder customized_upload_bg_list(CustomizedBackgroundInfo r1) {
            this.customized_upload_bg_list = r1;
            return this;
        }

        public Builder customized_word_content(CustomizeWordContent r1) {
            this.customized_word_content = r1;
            return this;
        }

        public Builder pre_set_bg_list(List<PreSetBackgroundInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.pre_set_bg_list = r1;
            return this;
        }

        public Builder privilege(RoomPrivilege r1) {
            this.privilege = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder text_color(TextColor r1) {
            this.text_color = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomBackgroundListRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomBackgroundListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURRENT_BG_TYPE = 0;
    }

    public GetRoomBackgroundListRes(Result r11, Integer r12, RoomPrivilege r13, List<PreSetBackgroundInfo> r14, CustomizedBackgroundInfo r15, CustomizeWordContent r16, TextColor r17, BasicLayoutURL r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetRoomBackgroundListRes(Result r2, Integer r3, RoomPrivilege r4, List<PreSetBackgroundInfo> r5, CustomizedBackgroundInfo r6, CustomizeWordContent r7, TextColor r8, BasicLayoutURL r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.current_bg_type = r3;
        this.privilege = r4;
        this.pre_set_bg_list = Internal.immutableCopyOf("pre_set_bg_list", r5);
        this.customized_upload_bg_list = r6;
        this.customized_word_content = r7;
        this.text_color = r8;
        this.basic_layout_url = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomBackgroundListRes) == true) goto L8;
        return false;
    L8:
        GetRoomBackgroundListRes r6 = (GetRoomBackgroundListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.current_bg_type, r6.current_bg_type) == false) goto L27;
        if (Internal.equals(this.privilege, r6.privilege) == false) goto L27;
        if (this.pre_set_bg_list.equals(r6.pre_set_bg_list) == false) goto L27;
        if (Internal.equals(this.customized_upload_bg_list, r6.customized_upload_bg_list) == false) goto L27;
        if (Internal.equals(this.customized_word_content, r6.customized_word_content) == false) goto L27;
        if (Internal.equals(this.text_color, r6.text_color) == false) goto L27;
        if (Internal.equals(this.basic_layout_url, r6.basic_layout_url) == false) goto L27;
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
        Integer r6 = this.current_bg_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RoomPrivilege r9 = this.privilege;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.pre_set_bg_list.hashCode()) * 37;
        CustomizedBackgroundInfo r12 = this.customized_upload_bg_list;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CustomizeWordContent r15 = this.customized_word_content;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        TextColor r18 = this.text_color;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        BasicLayoutURL r21 = this.basic_layout_url;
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
        r0.current_bg_type = this.current_bg_type.intValue();
        r0.privilege = this.privilege;
        r0.pre_set_bg_list = Internal.copyOf(this.pre_set_bg_list);
        r0.customized_upload_bg_list = this.customized_upload_bg_list;
        r0.customized_word_content = this.customized_word_content;
        r0.text_color = this.text_color;
        r0.basic_layout_url = this.basic_layout_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
