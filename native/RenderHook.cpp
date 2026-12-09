#include <iostream>
#include <vector>

namespace JennyArchive {
    class RenderHook {
    public:
        void Initialize() {
            std::cout << "[RenderHook] Initializing archived texture support..." << std::endl;
        }
    };
}
