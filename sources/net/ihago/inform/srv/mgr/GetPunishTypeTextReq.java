package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPunishTypeTextReq extends AndroidMessage<GetPunishTypeTextReq, Builder> {
    public static final ProtoAdapter<GetPunishTypeTextReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPunishTypeTextReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.inform.srv.mgr.PunishItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<PunishItem> cur_punish;

    @WireField(adapter = "net.ihago.inform.srv.mgr.PunishItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<PunishItem> next_punish;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> serial;

    public static final class Builder extends Message.Builder<GetPunishTypeTextReq, Builder> {
        public List<PunishItem> cur_punish;
        public List<PunishItem> next_punish;
        public List<String> serial;

        public Builder() {
            this.cur_punish = Internal.newMutableList();
            this.next_punish = Internal.newMutableList();
            this.serial = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPunishTypeTextReq build() {
            return new GetPunishTypeTextReq(this.cur_punish, this.next_punish, this.serial, super.buildUnknownFields());
        }

        public Builder cur_punish(List<PunishItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.cur_punish = r1;
            return this;
        }

        public Builder next_punish(List<PunishItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.next_punish = r1;
            return this;
        }

        public Builder serial(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.serial = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPunishTypeTextReq> r0 = ProtoAdapter.newMessageAdapter(GetPunishTypeTextReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPunishTypeTextReq(List<PunishItem> r2, List<PunishItem> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPunishTypeTextReq(List<PunishItem> r2, List<PunishItem> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cur_punish = Internal.immutableCopyOf("cur_punish", r2);
        this.next_punish = Internal.immutableCopyOf("next_punish", r3);
        this.serial = Internal.immutableCopyOf("serial", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPunishTypeTextReq) == true) goto L8;
        return false;
    L8:
        GetPunishTypeTextReq r6 = (GetPunishTypeTextReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.cur_punish.equals(r6.cur_punish) == false) goto L17;
        if (this.next_punish.equals(r6.next_punish) == false) goto L17;
        if (this.serial.equals(r6.serial) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((((unknownFields().hashCode() * 37) + this.cur_punish.hashCode()) * 37) + this.next_punish.hashCode()) * 37) + this.serial.hashCode();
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
        r0.cur_punish = Internal.copyOf(this.cur_punish);
        r0.next_punish = Internal.copyOf(this.next_punish);
        r0.serial = Internal.copyOf(this.serial);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
