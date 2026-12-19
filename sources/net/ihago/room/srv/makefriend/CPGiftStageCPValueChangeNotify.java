package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CPGiftStageCPValueChangeNotify extends AndroidMessage<CPGiftStageCPValueChangeNotify, Builder> {
    public static final ProtoAdapter<CPGiftStageCPValueChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<CPGiftStageCPValueChangeNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CPData#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<CPData> cp_datas;

    public static final class Builder extends Message.Builder<CPGiftStageCPValueChangeNotify, Builder> {
        public List<CPData> cp_datas;

        public Builder() {
            this.cp_datas = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CPGiftStageCPValueChangeNotify build() {
            return new CPGiftStageCPValueChangeNotify(this.cp_datas, super.buildUnknownFields());
        }

        public Builder cp_datas(List<CPData> r1) {
            Internal.checkElementsNotNull(r1);
            this.cp_datas = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CPGiftStageCPValueChangeNotify> r0 = ProtoAdapter.newMessageAdapter(CPGiftStageCPValueChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CPGiftStageCPValueChangeNotify(List<CPData> r2) {
        this(r2, ByteString.EMPTY);
    }

    public CPGiftStageCPValueChangeNotify(List<CPData> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.cp_datas = Internal.immutableCopyOf("cp_datas", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CPGiftStageCPValueChangeNotify) == true) goto L8;
        return false;
    L8:
        CPGiftStageCPValueChangeNotify r6 = (CPGiftStageCPValueChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.cp_datas.equals(r6.cp_datas) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.cp_datas.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cp_datas = Internal.copyOf(this.cp_datas);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
