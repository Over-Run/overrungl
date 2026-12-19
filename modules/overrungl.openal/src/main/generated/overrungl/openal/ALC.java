// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("alc")
@NullMarked
public interface ALC {
    int ALC_FALSE = 0;
    int ALC_TRUE = 1;
    int ALC_FREQUENCY = 0x1007;
    int ALC_REFRESH = 0x1008;
    int ALC_SYNC = 0x1009;
    int ALC_MONO_SOURCES = 0x1010;
    int ALC_STEREO_SOURCES = 0x1011;
    int ALC_NO_ERROR = 0;
    int ALC_INVALID_DEVICE = 0xA001;
    int ALC_INVALID_CONTEXT = 0xA002;
    int ALC_INVALID_ENUM = 0xA003;
    int ALC_INVALID_VALUE = 0xA004;
    int ALC_OUT_OF_MEMORY = 0xA005;
    int ALC_MAJOR_VERSION = 0x1000;
    int ALC_MINOR_VERSION = 0x1001;
    int ALC_ATTRIBUTES_SIZE = 0x1002;
    int ALC_ALL_ATTRIBUTES = 0x1003;
    int ALC_DEFAULT_DEVICE_SPECIFIER = 0x1004;
    int ALC_DEVICE_SPECIFIER = 0x1005;
    int ALC_EXTENSIONS = 0x1006;
    int ALC_CAPTURE_DEVICE_SPECIFIER = 0x310;
    int ALC_CAPTURE_DEFAULT_DEVICE_SPECIFIER = 0x311;
    int ALC_CAPTURE_SAMPLES = 0x312;
    int ALC_DEFAULT_ALL_DEVICES_SPECIFIER = 0x1012;
    int ALC_ALL_DEVICES_SPECIFIER = 0x1013;

    @FFMDefinition("ALCcontext* alcCreateContext(ALCdevice* device, const ALCint* attrlist)")
    MemorySegment CreateContext(@FFMNullable MemorySegment device, @FFMNullable MemorySegment attrlist);

    @FFMDefinition("ALCboolean alcMakeContextCurrent(ALCcontext* context)")
    boolean MakeContextCurrent(@FFMNullable MemorySegment context);

    @FFMDefinition("void alcProcessContext(ALCcontext* context)")
    void ProcessContext(@FFMNullable MemorySegment context);

    @FFMDefinition("void alcSuspendContext(ALCcontext* context)")
    void SuspendContext(@FFMNullable MemorySegment context);

    @FFMDefinition("void alcDestroyContext(ALCcontext* context)")
    void DestroyContext(@FFMNullable MemorySegment context);

    @FFMDefinition("ALCcontext* alcGetCurrentContext()")
    MemorySegment GetCurrentContext();

    @FFMDefinition("ALCdevice* alcGetContextsDevice(ALCcontext* context)")
    MemorySegment GetContextsDevice(@FFMNullable MemorySegment context);

    @FFMDefinition("ALCdevice* alcOpenDevice(const ALCchar* devicename)")
    MemorySegment OpenDevice(@FFMNullable MemorySegment devicename);

    @FFMDefinition("ALCboolean alcCloseDevice(ALCdevice* device)")
    boolean CloseDevice(@FFMNullable MemorySegment device);

    @FFMDefinition("ALCenum alcGetError(ALCdevice* device)")
    int GetError(@FFMNullable MemorySegment device);

    @FFMDefinition("ALCboolean alcIsExtensionPresent(ALCdevice* device, const ALCchar* extname)")
    boolean IsExtensionPresent(@FFMNullable MemorySegment device, @FFMNullable MemorySegment extname);

    @FFMDefinition("ALCvoid* alcGetProcAddress(ALCdevice* device, const ALCchar* funcname)")
    MemorySegment GetProcAddress(@FFMNullable MemorySegment device, @FFMNullable MemorySegment funcname);

    @FFMDefinition("ALCenum alcGetEnumValue(ALCdevice* device, const ALCchar* enumname)")
    int GetEnumValue(@FFMNullable MemorySegment device, @FFMNullable MemorySegment enumname);

    @FFMDefinition("const ALCchar* alcGetString(ALCdevice* device, ALCenum param)")
    MemorySegment GetString(@FFMNullable MemorySegment device, int param);

    @FFMDefinition("void alcGetIntegerv(ALCdevice* device, ALCenum param, ALCsizei size, ALCint* values)")
    void GetIntegerv(@FFMNullable MemorySegment device, int param, int size, @FFMNullable MemorySegment values);

    @FFMDefinition("ALCdevice* alcCaptureOpenDevice(const ALCchar* devicename, ALCuint frequency, ALCenum format, ALCsizei buffersize)")
    MemorySegment CaptureOpenDevice(@FFMNullable MemorySegment devicename, int frequency, int format, int buffersize);

    @FFMDefinition("ALCboolean alcCaptureCloseDevice(ALCdevice* device)")
    boolean CaptureCloseDevice(@FFMNullable MemorySegment device);

    @FFMDefinition("void alcCaptureStart(ALCdevice* device)")
    void CaptureStart(@FFMNullable MemorySegment device);

    @FFMDefinition("void alcCaptureStop(ALCdevice* device)")
    void CaptureStop(@FFMNullable MemorySegment device);

    @FFMDefinition("void alcCaptureSamples(ALCdevice* device, ALCvoid* buffer, ALCsizei samples)")
    void CaptureSamples(@FFMNullable MemorySegment device, @FFMNullable MemorySegment buffer, int samples);


    static ALC create(SymbolLookup lookup) {
        OpenALLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(ALC.class, cfg);
    }

    static ALC load() {
        return create(OpenALLibrary.lookup());
    }

}
