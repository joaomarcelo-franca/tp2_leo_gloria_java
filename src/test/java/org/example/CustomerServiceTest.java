package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    @Test
    void cadastroIdadeValida(){
        int idadeValida = 24;
        CustomerService customerService = new CustomerService();
        boolean testIdade = customerService.registerCustomer(new Customer(2, "Joaquim","joaomarcedlo@gmail.com", idadeValida, true));
        assertTrue(testIdade,
                () -> "Idade nao permitida");
    }

    @Test
    void cadastroIdadeInvalidaAlemValorLimite(){
        int idadeValida = 104;
        CustomerService customerService = new CustomerService();
        boolean testIdade = customerService.registerCustomer(new Customer(2, "Joaquim","joaomarcedlo@gmail.com", idadeValida, true));
        assertFalse(testIdade,
                () -> "Idade nao permitida");
    }

    @Test
    void cadastroIdadeInvalidaAlemValorMinimo(){
        int idadeValida = 4;
        CustomerService customerService = new CustomerService();
        boolean testIdade = customerService.registerCustomer(new Customer(2, "Joaquim","joaomarcedlo@gmail.com", idadeValida, true));
        assertFalse(testIdade,
                () -> "Idade nao permitida");
    }


    @Test
    void atualizacaoClienteAtivo(){
        CustomerService customerService = new CustomerService();
        Customer customer1 = new Customer(2, "Joaquim","joaomarcedlo@gmail.com", 22, true);
        boolean test = customerService.updateCustomer(customer1, "Joaquim Jose", "josejoaquim@gmail.com", 24);
        assertTrue(test);
//        Um erro nesse teste, na verdade na construcao do codigo foi que na hora de atualizar nao tem verificacao de idade, nem nome, nem email, ou seja
//        o Customer pode ser atualizado com idade < 18;
    }

    @Test
    void atualizacaoClienteInativo(){
        CustomerService customerService = new CustomerService();
        Customer customer1 = new Customer(2, "Joaquim","joaomarcedlo@gmail.com", 22, false);
        boolean test = customerService.updateCustomer(customer1, "Joaquim Jose", "josejoaquim@gmail.com", 24);
        assertFalse(test);
//        Um erro nesse teste, na verdade na construcao do codigo foi que na hora de atualizar nao tem verificacao de idade, nem nome, nem email, ou seja
//        o Customer pode ser atualizado com idade < 18;
    }

    @Test
    void excluirCustomerAtivo(){
        CustomerService customerService = new CustomerService();
        Customer customer1 = new Customer(2, "Joaquim","joaomarcedlo@gmail.com", 22, true);
        boolean test = customerService.deleteCustomer(customer1);
        assertTrue(test);
    }


    @Test
    void excluirCustomerInativo(){
        CustomerService customerService = new CustomerService();
        Customer customer1 = new Customer(2, "Joaquim","joaomarcedlo@gmail.com", 22, false);
        boolean test = customerService.deleteCustomer(customer1);
        assertFalse(test);
    }


    @Test
    void validacaoEmailValido(){
        CustomerService customerService = new CustomerService();
        Customer customer1 = new Customer(2, "Joaquim","joaomarcedlo@gmail.com", 22, false);
        boolean test = customerService.registerCustomer(customer1);
        assertTrue(test);
    }

    @Test
    void validacaoEmailInvalido(){
        CustomerService customerService = new CustomerService();
        Customer customer1 = new Customer(2, "Joaquim","joaomarcedlogmail.com", 22, false);
        boolean test = customerService.registerCustomer(customer1);
        assertFalse(test);
    }

    @Test
    void validacaoEmailInvalido2(){
        CustomerService customerService = new CustomerService();
        Customer customer1 = new Customer(2, "Joaquim","joaomarcedlo@", 22, false);
        boolean test = customerService.registerCustomer(customer1);
        assertFalse(test);
    }

    @Test
    void validacaoCadastroCompleto(){
        CustomerService customerService = new CustomerService();
        Customer customer1 = new Customer(2, "Joaquim","joaomarcedlo@gmail.com", 22, false);
        boolean test = customerService.registerCustomer(customer1);
        assertTrue(test);
    }
}