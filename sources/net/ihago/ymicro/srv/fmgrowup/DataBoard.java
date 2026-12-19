package net.ihago.ymicro.srv.fmgrowup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DataBoard extends AndroidMessage<DataBoard, Builder> {
    public static final ProtoAdapter<DataBoard> ADAPTER = null;
    public static final Parcelable.Creator<DataBoard> CREATOR = null;
    public static final Integer DEFAULT_DATA_BOARD_LATITUDE_TYPE = null;
    public static final Integer DEFAULT_DATA_BOARD_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer data_board_latitude_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer data_board_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> datas;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> days;

    public static final class Builder extends Message.Builder<DataBoard, Builder> {
        public int data_board_latitude_type;
        public int data_board_type;
        public Map<String, String> datas;
        public List<String> days;

        public Builder() {
            this.days = Internal.newMutableList();
            this.datas = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DataBoard build() {
            return new DataBoard(Integer.valueOf(this.data_board_type), Integer.valueOf(this.data_board_latitude_type), this.days, this.datas, super.buildUnknownFields());
        }

        public Builder data_board_latitude_type(Integer r1) {
            this.data_board_latitude_type = r1.intValue();
            return this;
        }

        public Builder data_board_type(Integer r1) {
            this.data_board_type = r1.intValue();
            return this;
        }

        public Builder datas(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.datas = r1;
            return this;
        }

        public Builder days(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.days = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DataBoard> r0 = ProtoAdapter.newMessageAdapter(DataBoard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DATA_BOARD_TYPE = 0;
        DEFAULT_DATA_BOARD_LATITUDE_TYPE = 0;
    }

    public DataBoard(Integer r7, Integer r8, List<String> r9, Map<String, String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public DataBoard(Integer r2, Integer r3, List<String> r4, Map<String, String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.data_board_type = r2;
        this.data_board_latitude_type = r3;
        this.days = Internal.immutableCopyOf("days", r4);
        this.datas = Internal.immutableCopyOf("datas", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DataBoard) == true) goto L8;
        return false;
    L8:
        DataBoard r6 = (DataBoard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.data_board_type, r6.data_board_type) == false) goto L19;
        if (Internal.equals(this.data_board_latitude_type, r6.data_board_latitude_type) == false) goto L19;
        if (this.days.equals(r6.days) == false) goto L19;
        if (this.datas.equals(r6.datas) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.data_board_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.data_board_latitude_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.days.hashCode()) * 37) + this.datas.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.data_board_type = this.data_board_type.intValue();
        r0.data_board_latitude_type = this.data_board_latitude_type.intValue();
        r0.days = Internal.copyOf(this.days);
        r0.datas = Internal.copyOf(this.datas);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
