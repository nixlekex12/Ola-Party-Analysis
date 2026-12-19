package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopupList extends AndroidMessage<PopupList, Builder> {
    public static final ProtoAdapter<PopupList> ADAPTER = null;
    public static final Parcelable.Creator<PopupList> CREATOR = null;
    public static final Integer DEFAULT_LIST_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer list_type;

    @WireField(adapter = "net.ihago.rec.srv.home.PopupInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<PopupInfo> popups;

    public static final class Builder extends Message.Builder<PopupList, Builder> {
        public int list_type;
        public List<PopupInfo> popups;

        public Builder() {
            this.popups = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopupList build() {
            return new PopupList(Integer.valueOf(this.list_type), this.popups, super.buildUnknownFields());
        }

        public Builder list_type(Integer r1) {
            this.list_type = r1.intValue();
            return this;
        }

        public Builder popups(List<PopupInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.popups = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PopupList> r0 = ProtoAdapter.newMessageAdapter(PopupList.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIST_TYPE = 0;
    }

    public PopupList(Integer r2, List<PopupInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PopupList(Integer r2, List<PopupInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.list_type = r2;
        this.popups = Internal.immutableCopyOf("popups", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopupList) == true) goto L8;
        return false;
    L8:
        PopupList r6 = (PopupList) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.list_type, r6.list_type) == false) goto L15;
        if (this.popups.equals(r6.popups) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.list_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.popups.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.list_type = this.list_type.intValue();
        r0.popups = Internal.copyOf(this.popups);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
