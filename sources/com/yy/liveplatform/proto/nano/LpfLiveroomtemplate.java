package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfLiveroomtemplate {

    public static final class GetLiveRoomInfoReq extends h {
        private static volatile GetLiveRoomInfoReq[] _emptyArray;
        public long sid;

        public GetLiveRoomInfoReq() {
            clear();
        }

        public static GetLiveRoomInfoReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveRoomInfoReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveRoomInfoReq parseFrom(a r1) throws IOException {
            return new GetLiveRoomInfoReq().mergeFrom(r1);
        }

        public static GetLiveRoomInfoReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveRoomInfoReq) h.mergeFrom(new GetLiveRoomInfoReq(), r1);
        }

        public GetLiveRoomInfoReq clear() {
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 != 0) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveRoomInfoReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            super.writeTo(r6);
        }
    }

    public static final class GetLiveRoomInfoResp extends h {
        private static volatile GetLiveRoomInfoResp[] _emptyArray;
        public int code;
        public LiveRoomInfo liveRoomInfo;
        public String message;
        public long timestamp;

        public GetLiveRoomInfoResp() {
            clear();
        }

        public static GetLiveRoomInfoResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveRoomInfoResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveRoomInfoResp parseFrom(a r1) throws IOException {
            return new GetLiveRoomInfoResp().mergeFrom(r1);
        }

        public static GetLiveRoomInfoResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveRoomInfoResp) h.mergeFrom(new GetLiveRoomInfoResp(), r1);
        }

        public GetLiveRoomInfoResp clear() {
            this.code = 0;
            this.message = "";
            this.liveRoomInfo = null;
            this.timestamp = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            LiveRoomInfo r2 = this.liveRoomInfo;
            if (r2 == null) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        L11:
            long r3 = this.timestamp;
            if (r3 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(4, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveRoomInfoResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.liveRoomInfo != null) goto L19;
            this.liveRoomInfo = new LiveRoomInfo();
        L19:
            r3.readMessage(this.liveRoomInfo);
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.timestamp = r3.readInt64();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r6.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r6.writeString(2, this.message);
        L8:
            LiveRoomInfo r1 = this.liveRoomInfo;
            if (r1 == null) goto L11;
            r6.writeMessage(3, r1);
        L11:
            long r2 = this.timestamp;
            if (r2 == 0) goto L14;
            r6.writeInt64(4, r2);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class InteractiveModule extends h {
        private static volatile InteractiveModule[] _emptyArray;
        public String info;
        public int type;

        public InteractiveModule() {
            clear();
        }

        public static InteractiveModule[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InteractiveModule[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InteractiveModule parseFrom(a r1) throws IOException {
            return new InteractiveModule().mergeFrom(r1);
        }

        public static InteractiveModule parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InteractiveModule) h.mergeFrom(new InteractiveModule(), r1);
        }

        public InteractiveModule clear() {
            this.type = 0;
            this.info = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.type;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.info.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.info);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InteractiveModule mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            int r1 = r3.readInt32();
            if (r1 != 0) goto L2;
            this.type = r1;
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.info = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.type;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.info.equals("") == true) goto L8;
            r3.writeString(2, this.info);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class LiveBgInfo extends h {
        private static volatile LiveBgInfo[] _emptyArray;
        public String imageUrl;

        public LiveBgInfo() {
            clear();
        }

        public static LiveBgInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveBgInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveBgInfo parseFrom(a r1) throws IOException {
            return new LiveBgInfo().mergeFrom(r1);
        }

        public static LiveBgInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveBgInfo) h.mergeFrom(new LiveBgInfo(), r1);
        }

        public LiveBgInfo clear() {
            this.imageUrl = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.imageUrl.equals("") == false) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeStringSize(1, this.imageUrl);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveBgInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 10) goto L7;
            this.imageUrl = r3.readString();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            if (this.imageUrl.equals("") == true) goto L5;
            r3.writeString(1, this.imageUrl);
        L5:
            super.writeTo(r3);
        }
    }

    public static final class LiveInterConnectingViewInfo extends h {
        private static volatile LiveInterConnectingViewInfo[] _emptyArray;
        public LpfLiveinterconnect.LiveInterconnectingInfo connectingInfo;
        public boolean isFixPositionCount;

        public LiveInterConnectingViewInfo() {
            clear();
        }

        public static LiveInterConnectingViewInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInterConnectingViewInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInterConnectingViewInfo parseFrom(a r1) throws IOException {
            return new LiveInterConnectingViewInfo().mergeFrom(r1);
        }

        public static LiveInterConnectingViewInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInterConnectingViewInfo) h.mergeFrom(new LiveInterConnectingViewInfo(), r1);
        }

        public LiveInterConnectingViewInfo clear() {
            this.connectingInfo = null;
            this.isFixPositionCount = false;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LpfLiveinterconnect.LiveInterconnectingInfo r1 = this.connectingInfo;
            if (r1 == null) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r1);
        L5:
            boolean r2 = this.isFixPositionCount;
            if (r2 == true) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeBoolSize(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInterConnectingViewInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 10) goto L7;
            if (this.connectingInfo != null) goto L15;
            this.connectingInfo = new LpfLiveinterconnect.LiveInterconnectingInfo();
        L15:
            r3.readMessage(this.connectingInfo);
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.isFixPositionCount = r3.readBool();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            LpfLiveinterconnect.LiveInterconnectingInfo r0 = this.connectingInfo;
            if (r0 == null) goto L5;
            r3.writeMessage(1, r0);
        L5:
            boolean r1 = this.isFixPositionCount;
            if (r1 == false) goto L8;
            r3.writeBool(2, r1);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class LiveRoomInfo extends h {
        private static volatile LiveRoomInfo[] _emptyArray;
        public int ahchorMediaType;
        public int anchorLiveStatus;
        public long anchorUid;
        public LpfUser.UserInfo anchorUserInfo;
        public int businessType;
        public LpfLiveinfo.ChannelLiveInfo channelInfo;
        public String extend;
        public InteractiveModule interactiveModule;
        public LiveBgInfo liveBgInfo;
        public LiveShareInfo liveShareInfo;
        public LiveViewModule liveViewModule;
        public long sid;

        public LiveRoomInfo() {
            clear();
        }

        public static LiveRoomInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveRoomInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveRoomInfo parseFrom(a r1) throws IOException {
            return new LiveRoomInfo().mergeFrom(r1);
        }

        public static LiveRoomInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveRoomInfo) h.mergeFrom(new LiveRoomInfo(), r1);
        }

        public LiveRoomInfo clear() {
            this.anchorUid = 0;
            this.sid = 0;
            this.businessType = 0;
            this.liveViewModule = null;
            this.interactiveModule = null;
            this.liveBgInfo = null;
            this.liveShareInfo = null;
            this.anchorLiveStatus = 0;
            this.ahchorMediaType = 0;
            this.extend = "";
            this.channelInfo = null;
            this.anchorUserInfo = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.anchorUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.sid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            LiveViewModule r4 = this.liveViewModule;
            if (r4 == null) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(4, r4);
        L14:
            InteractiveModule r5 = this.interactiveModule;
            if (r5 == null) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(5, r5);
        L17:
            LiveBgInfo r6 = this.liveBgInfo;
            if (r6 == null) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(6, r6);
        L20:
            LiveShareInfo r7 = this.liveShareInfo;
            if (r7 == null) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(7, r7);
        L23:
            int r8 = this.anchorLiveStatus;
            if (r8 == 0) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(8, r8);
        L26:
            int r9 = this.ahchorMediaType;
            if (r9 == 0) goto L30;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(9, r9);
        L30:
            if (this.extend.equals("") == true) goto L32;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(10, this.extend);
        L32:
            LpfLiveinfo.ChannelLiveInfo r10 = this.channelInfo;
            if (r10 == null) goto L35;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(11, r10);
        L35:
            LpfUser.UserInfo r11 = this.anchorUserInfo;
            if (r11 != null) goto L38;
            return r0;
        L38:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(12, r11);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveRoomInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            switch(r0) {
                case 0: goto L48;
                case 8: goto L47;
                case 16: goto L46;
                case 24: goto L45;
                case 34: goto L41;
                case 42: goto L37;
                case 50: goto L33;
                case 58: goto L29;
                case 64: goto L23;
                case 72: goto L16;
                case 82: goto L15;
                case 90: goto L12;
                case 98: goto L8;
                default: goto L5;
            };
        L8:
            if (this.anchorUserInfo != null) goto L10;
            this.anchorUserInfo = new LpfUser.UserInfo();
        L10:
            h r1 = this.anchorUserInfo;
        L44:
            r3.readMessage(r1);
            goto L2
        L12:
            if (this.channelInfo != null) goto L14;
            this.channelInfo = new LpfLiveinfo.ChannelLiveInfo();
        L14:
            r1 = this.channelInfo;
            goto L44
        L15:
            this.extend = r3.readString();
            goto L2
        L16:
            int r2 = r3.readInt32();
            if (r2 == 0) goto L22;
            if (r2 == 1) goto L22;
            if (r2 != 2) goto L2;
        L22:
            this.ahchorMediaType = r2;
            goto L2
        L23:
            int r4 = r3.readInt32();
            if (r4 == 0) goto L27;
            if (r4 != 1) goto L2;
        L27:
            this.anchorLiveStatus = r4;
            goto L2
        L29:
            if (this.liveShareInfo != null) goto L31;
            this.liveShareInfo = new LiveShareInfo();
        L31:
            r1 = this.liveShareInfo;
            goto L44
        L33:
            if (this.liveBgInfo != null) goto L35;
            this.liveBgInfo = new LiveBgInfo();
        L35:
            r1 = this.liveBgInfo;
            goto L44
        L37:
            if (this.interactiveModule != null) goto L39;
            this.interactiveModule = new InteractiveModule();
        L39:
            r1 = this.interactiveModule;
            goto L44
        L41:
            if (this.liveViewModule != null) goto L43;
            this.liveViewModule = new LiveViewModule();
        L43:
            r1 = this.liveViewModule;
            goto L44
        L45:
            this.businessType = r3.readInt32();
            goto L2
        L46:
            this.sid = r3.readInt64();
            goto L2
        L47:
            this.anchorUid = r3.readInt64();
            goto L2
        L48:
            return this;
        L5:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.anchorUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            LiveViewModule r3 = this.liveViewModule;
            if (r3 == null) goto L14;
            r6.writeMessage(4, r3);
        L14:
            InteractiveModule r4 = this.interactiveModule;
            if (r4 == null) goto L17;
            r6.writeMessage(5, r4);
        L17:
            LiveBgInfo r5 = this.liveBgInfo;
            if (r5 == null) goto L20;
            r6.writeMessage(6, r5);
        L20:
            LiveShareInfo r7 = this.liveShareInfo;
            if (r7 == null) goto L23;
            r6.writeMessage(7, r7);
        L23:
            int r8 = this.anchorLiveStatus;
            if (r8 == 0) goto L26;
            r6.writeInt32(8, r8);
        L26:
            int r9 = this.ahchorMediaType;
            if (r9 == 0) goto L30;
            r6.writeInt32(9, r9);
        L30:
            if (this.extend.equals("") == true) goto L32;
            r6.writeString(10, this.extend);
        L32:
            LpfLiveinfo.ChannelLiveInfo r10 = this.channelInfo;
            if (r10 == null) goto L35;
            r6.writeMessage(11, r10);
        L35:
            LpfUser.UserInfo r11 = this.anchorUserInfo;
            if (r11 == null) goto L38;
            r6.writeMessage(12, r11);
        L38:
            super.writeTo(r6);
        }
    }

    public static final class LiveShareInfo extends h {
        private static volatile LiveShareInfo[] _emptyArray;
        public String coverUrl;
        public String showUrl;

        public LiveShareInfo() {
            clear();
        }

        public static LiveShareInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveShareInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveShareInfo parseFrom(a r1) throws IOException {
            return new LiveShareInfo().mergeFrom(r1);
        }

        public static LiveShareInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveShareInfo) h.mergeFrom(new LiveShareInfo(), r1);
        }

        public LiveShareInfo clear() {
            this.coverUrl = "";
            this.showUrl = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.coverUrl.equals("") == true) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.coverUrl);
        L6:
            if (this.showUrl.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.showUrl);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveShareInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 10) goto L7;
            this.coverUrl = r3.readString();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.showUrl = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            if (this.coverUrl.equals("") == true) goto L6;
            r4.writeString(1, this.coverUrl);
        L6:
            if (this.showUrl.equals("") == true) goto L8;
            r4.writeString(2, this.showUrl);
        L8:
            super.writeTo(r4);
        }
    }

    public static final class LiveViewModule extends h {
        private static volatile LiveViewModule[] _emptyArray;
        public String info;
        public int type;

        public LiveViewModule() {
            clear();
        }

        public static LiveViewModule[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveViewModule[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveViewModule parseFrom(a r1) throws IOException {
            return new LiveViewModule().mergeFrom(r1);
        }

        public static LiveViewModule parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveViewModule) h.mergeFrom(new LiveViewModule(), r1);
        }

        public LiveViewModule clear() {
            this.type = 0;
            this.info = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.type;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.info.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.info);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveViewModule mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L20;
            if (r0 != 8) goto L7;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L19;
            if (r1 == 1) goto L19;
            if (r1 != 2) goto L2;
        L19:
            this.type = r1;
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.info = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L20:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.type;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.info.equals("") == true) goto L8;
            r3.writeString(2, this.info);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class UpdateInteractiveModuleReq extends h {
        private static volatile UpdateInteractiveModuleReq[] _emptyArray;
        public long sid;
        public int type;

        public UpdateInteractiveModuleReq() {
            clear();
        }

        public static UpdateInteractiveModuleReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateInteractiveModuleReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateInteractiveModuleReq parseFrom(a r1) throws IOException {
            return new UpdateInteractiveModuleReq().mergeFrom(r1);
        }

        public static UpdateInteractiveModuleReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateInteractiveModuleReq) h.mergeFrom(new UpdateInteractiveModuleReq(), r1);
        }

        public UpdateInteractiveModuleReq clear() {
            this.sid = 0;
            this.type = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.type;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateInteractiveModuleReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = r3.readInt32();
            if (r1 != 0) goto L2;
            this.type = r1;
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.type;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class UpdateInteractiveModuleResp extends h {
        private static volatile UpdateInteractiveModuleResp[] _emptyArray;
        public int code;
        public String info;
        public String message;
        public long timestamp;

        public UpdateInteractiveModuleResp() {
            clear();
        }

        public static UpdateInteractiveModuleResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateInteractiveModuleResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateInteractiveModuleResp parseFrom(a r1) throws IOException {
            return new UpdateInteractiveModuleResp().mergeFrom(r1);
        }

        public static UpdateInteractiveModuleResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateInteractiveModuleResp) h.mergeFrom(new UpdateInteractiveModuleResp(), r1);
        }

        public UpdateInteractiveModuleResp clear() {
            this.code = 0;
            this.message = "";
            this.info = "";
            this.timestamp = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L9:
            if (this.info.equals("") == true) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.info);
        L11:
            long r2 = this.timestamp;
            if (r2 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(4, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateInteractiveModuleResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.info = r3.readString();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.timestamp = r3.readInt64();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r6.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L9;
            r6.writeString(2, this.message);
        L9:
            if (this.info.equals("") == true) goto L11;
            r6.writeString(3, this.info);
        L11:
            long r1 = this.timestamp;
            if (r1 == 0) goto L14;
            r6.writeInt64(4, r1);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class UpdateLiveRoomInfoBroadcast extends h {
        private static volatile UpdateLiveRoomInfoBroadcast[] _emptyArray;
        public LiveRoomInfo liveRoomInfo;
        public long timestamp;

        public UpdateLiveRoomInfoBroadcast() {
            clear();
        }

        public static UpdateLiveRoomInfoBroadcast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateLiveRoomInfoBroadcast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateLiveRoomInfoBroadcast parseFrom(a r1) throws IOException {
            return new UpdateLiveRoomInfoBroadcast().mergeFrom(r1);
        }

        public static UpdateLiveRoomInfoBroadcast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateLiveRoomInfoBroadcast) h.mergeFrom(new UpdateLiveRoomInfoBroadcast(), r1);
        }

        public UpdateLiveRoomInfoBroadcast clear() {
            this.liveRoomInfo = null;
            this.timestamp = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LiveRoomInfo r1 = this.liveRoomInfo;
            if (r1 == null) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r1);
        L5:
            long r2 = this.timestamp;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateLiveRoomInfoBroadcast mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 10) goto L7;
            if (this.liveRoomInfo != null) goto L15;
            this.liveRoomInfo = new LiveRoomInfo();
        L15:
            r3.readMessage(this.liveRoomInfo);
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.timestamp = r3.readInt64();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            LiveRoomInfo r0 = this.liveRoomInfo;
            if (r0 == null) goto L5;
            r6.writeMessage(1, r0);
        L5:
            long r1 = this.timestamp;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            super.writeTo(r6);
        }
    }
}
