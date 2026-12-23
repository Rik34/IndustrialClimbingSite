
document.addEventListener("DOMContentLoaded", function () {

    const menuButton = document.getElementById("menuButton");
    const navigation = document.getElementById("navigation");

    /*
     * МОБИЛЬНОЕ МЕНЮ
     */

    function closeMenu() {

        if (!menuButton || !navigation) {
            return;
        }

        navigation.classList.remove("active");

        menuButton.setAttribute("aria-expanded", "false");

    }


    if (menuButton && navigation) {

        menuButton.addEventListener("click", function () {

            const isOpen = navigation.classList.toggle("active");

            menuButton.setAttribute(
                "aria-expanded",
                String(isOpen)
            );

        });

    }


    /*
     * ПЕРЕХОДЫ ПО РАЗДЕЛАМ
     */

    const navigationLinks = document.querySelectorAll(
        'a[href^="#"]'
    );

    navigationLinks.forEach(function (link) {

        link.addEventListener("click", function (event) {

            const targetId = link.getAttribute("href");

            // Пустая ссылка логотипа возвращает наверх
            if (targetId === "#") {

                event.preventDefault();

                window.scrollTo({
                    top: 0,
                    behavior: "smooth"
                });

                closeMenu();

                return;
            }

            const target = document.querySelector(targetId);

            if (!target) {
                return;
            }

            event.preventDefault();

            target.scrollIntoView({

                behavior: "smooth",
                block: "start"

            });

            closeMenu();

        });

    });


    /*
     * ЗАКРЫТИЕ МОБИЛЬНОГО МЕНЮ
     * ПРИ НАЖАТИИ ВНЕ НЕГО
     */

    document.addEventListener("click", function (event) {

        if (!navigation || !menuButton) {
            return;
        }

        const clickedInsideMenu = navigation.contains(event.target);

        const clickedButton = menuButton.contains(event.target);

        if (!clickedInsideMenu && !clickedButton) {

            closeMenu();

        }

    });


    /*
     * ЗАКРЫТИЕ МЕНЮ ПРИ ИЗМЕНЕНИИ РАЗМЕРА ЭКРАНА
     */

    window.addEventListener("resize", function () {

        if (window.innerWidth > 850) {

            closeMenu();

        }

    });

});
