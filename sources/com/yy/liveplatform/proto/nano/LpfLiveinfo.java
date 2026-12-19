package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfLiveinfo {

    public static final class ChannelLiveInfo extends h {
        private static volatile ChannelLiveInfo[] _emptyArray;
        public boolean channelClose;
        public LpfChannel.ChannelManager[] channelManagers;
        public long liveEndTime;
        public String liveHlsUrl;
        public long liveStartTime;
        public int liveStatus;
        public String rtCoverUrl;
        public long sid;
        public String streamRoomId;
        public String title;
        public String uploadCoverUrl;
        public int watcherCount;

        public ChannelLiveInfo() {
            clear();
        }

        public static ChannelLiveInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ChannelLiveInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ChannelLiveInfo parseFrom(a r1) throws IOException {
            return new ChannelLiveInfo().mergeFrom(r1);
        }

        public static ChannelLiveInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ChannelLiveInfo) h.mergeFrom(new ChannelLiveInfo(), r1);
        }

        public ChannelLiveInfo clear() {
            this.sid = 0;
            this.title = "";
            this.rtCoverUrl = "";
            this.watcherCount = 0;
            this.liveStartTime = 0;
            this.liveEndTime = 0;
            this.liveStatus = 0;
            this.liveHlsUrl = "";
            this.uploadCoverUrl = "";
            this.channelManagers = LpfChannel.ChannelManager.emptyArray();
            this.channelClose = false;
            this.streamRoomId = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.title.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.title);
        L9:
            if (this.rtCoverUrl.equals("") == true) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.rtCoverUrl);
        L11:
            int r2 = this.watcherCount;
            if (r2 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r2);
        L14:
            long r5 = this.liveStartTime;
            if (r5 == 0) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(5, r5);
        L17:
            long r6 = this.liveEndTime;
            if (r6 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(6, r6);
        L20:
            int r3 = this.liveStatus;
            if (r3 == 0) goto L24;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(7, r3);
        L24:
            if (this.liveHlsUrl.equals("") == true) goto L27;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(8, this.liveHlsUrl);
        L27:
            if (this.uploadCoverUrl.equals("") == true) goto L29;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(9, this.uploadCoverUrl);
        L29:
            LpfChannel.ChannelManager[] r4 = this.channelManagers;
            if (r4 != null) goto L32;
        L40:
            boolean r7 = this.channelClose;
            if (r7 == false) goto L44;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(11, r7);
        L44:
            if (this.streamRoomId.equals("") == false) goto L46;
            return r0;
        L46:
            return r0 + CodedOutputByteBufferNano.computeStringSize(12, this.streamRoomId);
        L32:
            if (r4.length <= 0) goto L40;
            int r8 = 0;
        L34:
            LpfChannel.ChannelManager[] r9 = this.channelManagers;
            if (r8 >= r9.length) goto L40;
            LpfChannel.ChannelManager r10 = r9[r8];
            if (r10 == null) goto L39;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(10, r10);
        L39:
            r8 = r8 + 1;
            goto L34
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ChannelLiveInfo mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            switch(r0) {
                case 0: goto L34;
                case 8: goto L33;
                case 18: goto L32;
                case 26: goto L31;
                case 32: goto L30;
                case 40: goto L29;
                case 48: goto L28;
                case 56: goto L22;
                case 66: goto L21;
                case 74: goto L20;
                case 82: goto L9;
                case 88: goto L8;
                case 98: goto L7;
                default: goto L5;
            };
        L7:
            this.streamRoomId = r6.readString();
            goto L2
        L8:
            this.channelClose = r6.readBool();
            goto L2
        L9:
            int r1 = k.getRepeatedFieldArrayLength(r6, 82);
            LpfChannel.ChannelManager[] r2 = this.channelManagers;
            if (r2 != null) goto L12;
            int r3 = 0;
        L13:
            int r4 = r1 + r3;
            LpfChannel.ChannelManager[] r5 = new LpfChannel.ChannelManager[r4];
            if (r3 == 0) goto L17;
            System.arraycopy(r2, 0, r5, 0, r3);
        L17:
            if (r3 >= (r4 - 1)) goto L19;
            LpfChannel.ChannelManager r7 = new LpfChannel.ChannelManager();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L17
        L19:
            LpfChannel.ChannelManager r8 = new LpfChannel.ChannelManager();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.channelManagers = r5;
            goto L2
        L12:
            r3 = r2.length;
            goto L13
        L20:
            this.uploadCoverUrl = r6.readString();
            goto L2
        L21:
            this.liveHlsUrl = r6.readString();
            goto L2
        L22:
            int r9 = r6.readInt32();
            if (r9 == 0) goto L27;
            if (r9 != 1) goto L2;
        L27:
            this.liveStatus = r9;
            goto L2
        L28:
            this.liveEndTime = r6.readInt64();
            goto L2
        L29:
            this.liveStartTime = r6.readInt64();
            goto L2
        L30:
            this.watcherCount = r6.readInt32();
            goto L2
        L31:
            this.rtCoverUrl = r6.readString();
            goto L2
        L32:
            this.title = r6.readString();
            goto L2
        L33:
            this.sid = r6.readInt64();
            goto L2
        L34:
            return this;
        L5:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L6;
            r7.writeInt64(1, r0);
        L6:
            if (this.title.equals("") == true) goto L9;
            r7.writeString(2, this.title);
        L9:
            if (this.rtCoverUrl.equals("") == true) goto L11;
            r7.writeString(3, this.rtCoverUrl);
        L11:
            int r1 = this.watcherCount;
            if (r1 == 0) goto L14;
            r7.writeInt32(4, r1);
        L14:
            long r4 = this.liveStartTime;
            if (r4 == 0) goto L17;
            r7.writeInt64(5, r4);
        L17:
            long r5 = this.liveEndTime;
            if (r5 == 0) goto L20;
            r7.writeInt64(6, r5);
        L20:
            int r2 = this.liveStatus;
            if (r2 == 0) goto L24;
            r7.writeInt32(7, r2);
        L24:
            if (this.liveHlsUrl.equals("") == true) goto L27;
            r7.writeString(8, this.liveHlsUrl);
        L27:
            if (this.uploadCoverUrl.equals("") == true) goto L29;
            r7.writeString(9, this.uploadCoverUrl);
        L29:
            LpfChannel.ChannelManager[] r3 = this.channelManagers;
            if (r3 != null) goto L32;
        L40:
            boolean r6 = this.channelClose;
            if (r6 == false) goto L44;
            r7.writeBool(11, r6);
        L44:
            if (this.streamRoomId.equals("") == true) goto L46;
            r7.writeString(12, this.streamRoomId);
        L46:
            super.writeTo(r7);
            return;
        L32:
            if (r3.length <= 0) goto L40;
            int r8 = 0;
        L34:
            LpfChannel.ChannelManager[] r9 = this.channelManagers;
            if (r8 >= r9.length) goto L40;
            LpfChannel.ChannelManager r10 = r9[r8];
            if (r10 == null) goto L39;
            r7.writeMessage(10, r10);
        L39:
            r8 = r8 + 1;
            goto L34
        }
    }

    public static final class GetAllLivingLiveInfoReq extends h {
        private static volatile GetAllLivingLiveInfoReq[] _emptyArray;
        public int count;
        public int offset;

        public GetAllLivingLiveInfoReq() {
            clear();
        }

        public static GetAllLivingLiveInfoReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetAllLivingLiveInfoReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetAllLivingLiveInfoReq parseFrom(a r1) throws IOException {
            return new GetAllLivingLiveInfoReq().mergeFrom(r1);
        }

        public static GetAllLivingLiveInfoReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetAllLivingLiveInfoReq) h.mergeFrom(new GetAllLivingLiveInfoReq(), r1);
        }

        public GetAllLivingLiveInfoReq clear() {
            this.offset = 0;
            this.count = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.offset;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L5:
            int r2 = this.count;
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
        public GetAllLivingLiveInfoReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.offset = r3.readInt32();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.count = r3.readInt32();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.offset;
            if (r0 == 0) goto L5;
            r3.writeInt32(1, r0);
        L5:
            int r1 = this.count;
            if (r1 == 0) goto L8;
            r3.writeInt32(2, r1);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class GetAllLivingLiveInfoResp extends h {
        private static volatile GetAllLivingLiveInfoResp[] _emptyArray;
        public int code;
        public LiveInfo[] liveInfos;
        public String message;

        public GetAllLivingLiveInfoResp() {
            clear();
        }

        public static GetAllLivingLiveInfoResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetAllLivingLiveInfoResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetAllLivingLiveInfoResp parseFrom(a r1) throws IOException {
            return new GetAllLivingLiveInfoResp().mergeFrom(r1);
        }

        public static GetAllLivingLiveInfoResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetAllLivingLiveInfoResp) h.mergeFrom(new GetAllLivingLiveInfoResp(), r1);
        }

        public GetAllLivingLiveInfoResp clear() {
            this.code = 0;
            this.message = "";
            this.liveInfos = LiveInfo.emptyArray();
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
            LiveInfo[] r2 = this.liveInfos;
            if (r2 != null) goto L11;
        L19:
            return r0;
        L11:
            if (r2.length <= 0) goto L19;
            int r3 = 0;
        L13:
            LiveInfo[] r4 = this.liveInfos;
            if (r3 >= r4.length) goto L19;
            LiveInfo r5 = r4[r3];
            if (r5 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetAllLivingLiveInfoResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L26;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            LiveInfo[] r2 = this.liveInfos;
            if (r2 != null) goto L16;
            int r3 = 0;
        L17:
            int r4 = r1 + r3;
            LiveInfo[] r5 = new LiveInfo[r4];
            if (r3 == 0) goto L21;
            System.arraycopy(r2, 0, r5, 0, r3);
        L21:
            if (r3 >= (r4 - 1)) goto L23;
            LiveInfo r7 = new LiveInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L21
        L23:
            LiveInfo r8 = new LiveInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.liveInfos = r5;
            goto L2
        L16:
            r3 = r2.length;
            goto L17
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L26:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r4.writeString(2, this.message);
        L8:
            LiveInfo[] r1 = this.liveInfos;
            if (r1 != null) goto L11;
        L19:
            super.writeTo(r4);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
        L13:
            LiveInfo[] r3 = this.liveInfos;
            if (r2 >= r3.length) goto L19;
            LiveInfo r5 = r3[r2];
            if (r5 == null) goto L18;
            r4.writeMessage(3, r5);
        L18:
            r2 = r2 + 1;
            goto L13
        }
    }

    public static final class GetLiveInfoBySidReq extends h {
        private static volatile GetLiveInfoBySidReq[] _emptyArray;
        public long sid;

        public GetLiveInfoBySidReq() {
            clear();
        }

        public static GetLiveInfoBySidReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveInfoBySidReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveInfoBySidReq parseFrom(a r1) throws IOException {
            return new GetLiveInfoBySidReq().mergeFrom(r1);
        }

        public static GetLiveInfoBySidReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveInfoBySidReq) h.mergeFrom(new GetLiveInfoBySidReq(), r1);
        }

        public GetLiveInfoBySidReq clear() {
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
        public GetLiveInfoBySidReq mergeFrom(a r3) throws IOException {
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

    public static final class GetLiveInfoBySidResp extends h {
        private static volatile GetLiveInfoBySidResp[] _emptyArray;
        public int code;
        public LiveInfo liveInfo;
        public String message;

        public GetLiveInfoBySidResp() {
            clear();
        }

        public static GetLiveInfoBySidResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveInfoBySidResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveInfoBySidResp parseFrom(a r1) throws IOException {
            return new GetLiveInfoBySidResp().mergeFrom(r1);
        }

        public static GetLiveInfoBySidResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveInfoBySidResp) h.mergeFrom(new GetLiveInfoBySidResp(), r1);
        }

        public GetLiveInfoBySidResp clear() {
            this.code = 0;
            this.message = "";
            this.liveInfo = null;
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
            LiveInfo r2 = this.liveInfo;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveInfoBySidResp mergeFrom(a r3) throws IOException {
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
            if (this.liveInfo != null) goto L16;
            this.liveInfo = new LiveInfo();
        L16:
            r3.readMessage(this.liveInfo);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            LiveInfo r1 = this.liveInfo;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class GetLiveInfoByUidReq extends h {
        private static volatile GetLiveInfoByUidReq[] _emptyArray;
        public int liveBzType;
        public long uid;

        public GetLiveInfoByUidReq() {
            clear();
        }

        public static GetLiveInfoByUidReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveInfoByUidReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveInfoByUidReq parseFrom(a r1) throws IOException {
            return new GetLiveInfoByUidReq().mergeFrom(r1);
        }

        public static GetLiveInfoByUidReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveInfoByUidReq) h.mergeFrom(new GetLiveInfoByUidReq(), r1);
        }

        public GetLiveInfoByUidReq clear() {
            this.uid = 0;
            this.liveBzType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.liveBzType;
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
        public GetLiveInfoByUidReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.liveBzType = r3.readInt32();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.liveBzType;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class GetLiveInfoByUidResp extends h {
        private static volatile GetLiveInfoByUidResp[] _emptyArray;
        public int code;
        public LiveInfo liveInfo;
        public String message;

        public GetLiveInfoByUidResp() {
            clear();
        }

        public static GetLiveInfoByUidResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveInfoByUidResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveInfoByUidResp parseFrom(a r1) throws IOException {
            return new GetLiveInfoByUidResp().mergeFrom(r1);
        }

        public static GetLiveInfoByUidResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveInfoByUidResp) h.mergeFrom(new GetLiveInfoByUidResp(), r1);
        }

        public GetLiveInfoByUidResp clear() {
            this.code = 0;
            this.message = "";
            this.liveInfo = null;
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
            LiveInfo r2 = this.liveInfo;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveInfoByUidResp mergeFrom(a r3) throws IOException {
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
            if (this.liveInfo != null) goto L16;
            this.liveInfo = new LiveInfo();
        L16:
            r3.readMessage(this.liveInfo);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            LiveInfo r1 = this.liveInfo;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class LiveInfo extends h {
        private static volatile LiveInfo[] _emptyArray;
        public ChannelLiveInfo channelLiveInfo;
        public LpfUser.UserInfo userInfo;

        public LiveInfo() {
            clear();
        }

        public static LiveInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInfo parseFrom(a r1) throws IOException {
            return new LiveInfo().mergeFrom(r1);
        }

        public static LiveInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInfo) h.mergeFrom(new LiveInfo(), r1);
        }

        public LiveInfo clear() {
            this.userInfo = null;
            this.channelLiveInfo = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LpfUser.UserInfo r1 = this.userInfo;
            if (r1 == null) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r1);
        L5:
            ChannelLiveInfo r2 = this.channelLiveInfo;
            if (r2 != null) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L20;
            if (r0 == 10) goto L16;
            if (r0 != 18) goto L9;
            if (this.channelLiveInfo != null) goto L14;
            this.channelLiveInfo = new ChannelLiveInfo();
        L14:
            h r1 = this.channelLiveInfo;
        L19:
            r3.readMessage(r1);
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            if (this.userInfo != null) goto L18;
            this.userInfo = new LpfUser.UserInfo();
        L18:
            r1 = this.userInfo;
            goto L19
        L20:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            LpfUser.UserInfo r0 = this.userInfo;
            if (r0 == null) goto L5;
            r3.writeMessage(1, r0);
        L5:
            ChannelLiveInfo r1 = this.channelLiveInfo;
            if (r1 == null) goto L8;
            r3.writeMessage(2, r1);
        L8:
            super.writeTo(r3);
        }
    }
}
